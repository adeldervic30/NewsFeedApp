package etf.ri.rma.newsfeedapp.data.network

import android.util.Log
import etf.ri.rma.newsfeedapp.data.APIToken
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.RetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.dto.toNewsItem
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.regex.Pattern

class NewsDAO {

    private var apiService: NewsApiService = RetrofitInstance.api
    private val allStoriesCache = mutableListOf<NewsItem>()
    private val categoryFetchTimestamps = mutableMapOf<String, Long>()
    private val imageDAO = ImagaDAO()

    companion object {
        private const val CACHE_TIMEOUT_MS = 30_000L
        private val VALID_CATEGORIES = setOf(
            "general", "science", "sports", "business", "health",
            "entertainment", "tech", "politics", "food", "travel", "technology"
        )
    }

    init {
        allStoriesCache.addAll(NewsData.getAllNews())
    }

    fun setApiService(api: NewsApiService) {
        this.apiService = api
    }

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> = withContext(Dispatchers.IO) {
        if (category !in VALID_CATEGORIES) throw IllegalArgumentException("Invalid category: $category")

        val now = System.currentTimeMillis()
        val lastFetch = categoryFetchTimestamps[category] ?: 0L
        val useCache = now - lastFetch < CACHE_TIMEOUT_MS

        if (useCache) {
            return@withContext allStoriesCache.filter { it.category == category && it.isFeatured }
        }

        try {
            markOldFeaturedAsStandard(category)

            val response = apiService.getTopStoriesByCategory(
                apiToken = APIToken.getToken(),
                category = category,
                language = "en"
            )

            val newFeatured = response.data.take(3).map { article ->
                val item = article.toNewsItem(category).copy(isFeatured = true)

                val tags = item.imageUrl?.let { imageDAO.getTags(it) } ?: emptyList()
                item.imageTags = ArrayList(tags)

                item
            }

            newFeatured.forEach { newItem ->
                val existingIndex = allStoriesCache.indexOfFirst { it.uuid == newItem.uuid }
                if (existingIndex >= 0) {
                    allStoriesCache[existingIndex] = newItem
                } else {
                    allStoriesCache.add(newItem)
                }
            }

            categoryFetchTimestamps[category] = now
            return@withContext newFeatured
        } catch (e: Exception) {
            Log.e("NewsDAO", "Error fetching top stories: ${e.message}")
            throw e
        }
    }

    suspend fun getSimilarStories(uuid: String): List<NewsItem> = withContext(Dispatchers.IO) {
        try {
            val uuidPattern = Pattern.compile("^[0-9a-fA-F-]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$")
            if (!uuidPattern.matcher(uuid).matches()) {
                throw InvalidUUIDException("Invalid UUID: $uuid")
            }

            val response = apiService.getSimilarNews(
                uuid = uuid,
                apiToken = APIToken.getToken()
            )

            val similar = response.data.map { it.toNewsItem() }.take(2)

            similar.forEach { item ->
                if (allStoriesCache.none { it.uuid == item.uuid }) {
                    allStoriesCache.add(item)
                }
            }

            return@withContext similar

        } catch (e: InvalidUUIDException) {
            throw e
        } catch (e: Exception) {
            Log.e("NewsDAO", "Error fetching similar stories: ${e.message}")

            val target = allStoriesCache.find { it.uuid == uuid } ?: return@withContext emptyList()

            return@withContext allStoriesCache
                .filter { it.category == target.category && it.uuid != uuid }
                .sortedByDescending { similarityScore(it, target) }
                .take(2)
        }
    }

    private fun markOldFeaturedAsStandard(category: String) {
        for (i in allStoriesCache.indices) {
            val item = allStoriesCache[i]
            if (item.category == category && item.isFeatured) {
                allStoriesCache[i] = item.copy(isFeatured = false)
            }
        }
    }

    fun getAllNewsCached(): List<NewsItem> = allStoriesCache.toList()

    suspend fun getNewsByUUID(uuid: String): NewsItem? = withContext(Dispatchers.IO) {
        return@withContext allStoriesCache.find { it.uuid == uuid }
    }

    private fun similarityScore(a: NewsItem, b: NewsItem): Double {
        val wordsA = a.title.lowercase().split(" ").toSet()
        val wordsB = b.title.lowercase().split(" ").toSet()
        val intersect = wordsA.intersect(wordsB).size
        val union = wordsA.union(wordsB).size
        return if (union == 0) 0.0 else intersect.toDouble() / union
    }
}
