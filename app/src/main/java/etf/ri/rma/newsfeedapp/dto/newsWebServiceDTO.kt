package etf.ri.rma.newsfeedapp.dto

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName
import etf.ri.rma.newsfeedapp.model.NewsItem
import java.util.*

data class NewsResponse(
    @SerializedName("data") val data: List<Article>
)

data class Article(
    @SerializedName("uuid") val uuid: String,
    @SerializedName("source") val rawSource: JsonElement?,
    @SerializedName("author") val author: String?,
    @SerializedName("title") val title: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("url") val url: String?,
    @SerializedName("urlToImage") val urlToImage: String?,
    @SerializedName("publishedAt") val publishedAt: String?,
    @SerializedName("content") val content: String?
) {
    val source: Source?
        get() {
            return when {
                rawSource?.isJsonObject == true -> {
                    val obj = rawSource.asJsonObject
                    val id = obj.get("id")?.takeIf { !it.isJsonNull }?.asString
                    val name = obj.get("name")?.takeIf { !it.isJsonNull }?.asString
                    Source(id, name)
                }
                rawSource?.isJsonPrimitive == true -> {
                    Source(null, rawSource.asString)
                }
                else -> null
            }
        }
}

data class Source(
    @SerializedName("id") val id: String?,
    @SerializedName("name") val name: String?
)

fun Article.toNewsItem(category: String = "Uncategorized"): NewsItem {
    return NewsItem(
        uuid = this.uuid,
        title = this.title ?: "No title",
        snippet = this.description ?: "No description",
        imageUrl = this.urlToImage,
        category = category,
        isFeatured = false,
        source = this.source?.name ?: "Unknown",
        publishedDate = formatPublishedDate(this.publishedAt),
        imageTags = ArrayList()
    )
}

fun formatPublishedDate(publishedAt: String?): String {
    return publishedAt?.let {
        val parts = it.split("T")[0].split("-")
        if (parts.size == 3) {
            "${parts[2]}-${parts[1]}-${parts[0]}"
        } else {
            "Unknown Date"
        }
    } ?: "Unknown Date"
}
