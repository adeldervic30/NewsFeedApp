package etf.ri.rma.newsfeedapp.data.network

import android.util.Log
import etf.ri.rma.newsfeedapp.data.APIToken
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.dto.toNewsItem
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.*
import java.util.regex.Pattern

class NewsDAO {
    private var apiService: NewsApiService? = null

    fun setApiService(api: NewsApiService) {
        this.apiService = api
    }

    private fun requireApiService(): NewsApiService {
        return apiService ?: throw IllegalStateException("ApiService not initialized. Call setApiService() first.")
    }

    private val allStoriesCache = mutableListOf<NewsItem>()
    private val categoryTimestamps = mutableMapOf<String, Long>()

    companion object {
        private const val CACHE_DURATION = 30_000L
        private val VALID_CATEGORIES = setOf(
            "general", "science", "sports", "business", "health",
            "entertainment", "tech", "politics", "food", "travel", "technology"
        )
    }

    init {
        allStoriesCache.addAll(NewsData.getAllNews())
    }

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> = withContext(Dispatchers.IO) {
        if (category !in VALID_CATEGORIES) {
            throw IllegalArgumentException("Invalid category: $category")
        }

        val now = System.currentTimeMillis()
        val lastFetch = categoryTimestamps[category] ?: 0
        val useCache = now - lastFetch < CACHE_DURATION

        if (useCache) {
            return@withContext allStoriesCache.filter { it.category == category && it.isFeatured }
        }

        try {
            markOldFeaturedAsStandard(category)

            val apiCategory = if (category == "tech") "technology" else category

            val response = requireApiService().getTopStoriesByCategory(
                apiToken = APIToken.getToken(),
                category = apiCategory,
                language = "en"
            )

            val newItems = response.data.take(3).map { article ->
                article.toNewsItem(category).copy(isFeatured = true)
            }

            newItems.forEach { newItem ->
                val existingItem = allStoriesCache.find { it.uuid == newItem.uuid }
                if (existingItem != null) {
                    val index = allStoriesCache.indexOf(existingItem)
                    allStoriesCache[index] = existingItem.copy(isFeatured = true)
                } else {
                    allStoriesCache.add(newItem)
                }
            }

            categoryTimestamps[category] = now
            return@withContext newItems

        } catch (e: Exception) {
            Log.e("NewsDAO", "Failed to fetch news for category $category: ${e.message}")
            throw Exception("Failed to fetch news: ${e.message}")
        }
    }

    suspend fun getSimilarStories(uuid: String): List<NewsItem> = withContext(Dispatchers.IO) {
        try {
            val uuidRegex = Pattern.compile("^[0-9a-fA-F-]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$")
            if (!uuidRegex.matcher(uuid).matches()) {
                throw InvalidUUIDException("Invalid UUID format: $uuid")
            }

            val response = requireApiService().getSimilarNews(
                uuid = uuid,
                apiToken = APIToken.getToken()
            )

            val result = response.data.map { it.toNewsItem() }.take(2)

            result.forEach { story ->
                if (allStoriesCache.none { it.uuid == story.uuid }) {
                    allStoriesCache.add(story)
                }
            }

            return@withContext result

        } catch (e: InvalidUUIDException) {
            Log.e("NewsDAO", "UUID validation error: ${e.message}")
            throw e
        } catch (e: Exception) {
            Log.e("NewsDAO", "Error fetching similar stories: ${e.message}")

            val target = allStoriesCache.find { it.uuid == uuid } ?: return@withContext emptyList()

            return@withContext allStoriesCache
                .filter { it.category == target.category && it.uuid != uuid }
                .sortedByDescending { calculateSimilarity(it, target) }
                .take(2)
        }
    }

    fun markOldFeaturedAsStandard(category: String) {
        allStoriesCache.replaceAll { item ->
            if (item.category == category && item.isFeatured) {
                item.copy(isFeatured = false)
            } else item
        }
    }

    private fun calculateSimilarity(a: NewsItem, b: NewsItem): Double {
        val wordsA = a.title.lowercase().split(" ").toSet()
        val wordsB = b.title.lowercase().split(" ").toSet()
        val intersection = wordsA.intersect(wordsB)
        val union = wordsA.union(wordsB)
        return if (union.isEmpty()) 0.0 else intersection.size.toDouble() / union.size
    }
}