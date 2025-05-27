package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.network.NetworkModule
import etf.ri.rma.newsfeedapp.network.NewsDTO
import etf.ri.rma.newsfeedapp.network.NewsResponse
import java.time.LocalDateTime

class InvalidUUIDException(message: String) : Exception(message)

object NewsDAO {
    private const val API_KEY = "gWoQJlJPDcBsfwlc6Wvm4N7XHjHYNJz0cqcRwuMb"
    private val allNews = mutableListOf<NewsItem>()
    private val lastFetchedTimestamps = mutableMapOf<String, LocalDateTime>()
    private val fetchedNewsByUUID = mutableMapOf<String, List<NewsItem>>()

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> {
        val now = LocalDateTime.now()
        val lastFetched = lastFetchedTimestamps[category]
        val recentNews = allNews.filter { it.category == category }

        return if (lastFetched != null && now.minusSeconds(30).isBefore(lastFetched)) {
            recentNews
        } else {
            val response = NetworkModule.newsApi.getTopStoriesByCategory(API_KEY, category)
            val newNews = response.data.mapNotNull { it.toNewsItem() }

            val newUniqueNews = newNews.filterNot { newItem ->
                allNews.any { it.uuid == newItem.uuid }
            }

            allNews.addAll(newUniqueNews)
            lastFetchedTimestamps[category] = now

            val featured = newUniqueNews.map { it.copy(isFeatured = true) }
            featured + recentNews
        }
    }

    fun getAllStories(): List<NewsItem> = allNews

    suspend fun getSimilarStories(uuid: String): List<NewsItem> {
        val target = allNews.find { it.uuid == uuid }
            ?: throw InvalidUUIDException("Neispravan UUID: $uuid")

        val similar = allNews.filter {
            it.uuid != uuid && it.category == target.category
        }.take(2)

        fetchedNewsByUUID[uuid] = similar
        return similar
    }


    private fun NewsDTO.toNewsItem(): NewsItem? {
        return NewsItem(
            uuid = uuid ?: return null,
            title = title ?: return null,
            snippet = snippet ?: "",
            imageUrl = image_url,
            category = category?.firstOrNull() ?: "Nepoznata",
            isFeatured = false,
            source = source ?: "Nepoznat",
            publishedDate = published_at ?: ""
        )
    }
}
