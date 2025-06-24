package etf.ri.rma.newsfeedapp.data

import androidx.room.*
import etf.ri.rma.newsfeedapp.model.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.collections.map
import etf.ri.rma.newsfeedapp.model.relation.NewsTags

@Dao
interface SavedNewsDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: NewsEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTag(tag: TagEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrossRef(crossRef: NewsTagRelation): Long

    @Query("SELECT * FROM News WHERE uuid = :uuid LIMIT 1")
    suspend fun getNewsByUuid(uuid: String): NewsEntity?

    @Query("SELECT * FROM Tags WHERE value = :value LIMIT 1")
    suspend fun getTagByValue(value: String): TagEntity?

    @Transaction
    @Query("SELECT * FROM News")
    suspend fun getAllNewsWithTags(): List<NewsTags>

    @Transaction
    @Query("SELECT * FROM News WHERE id = :newsId")
    suspend fun getNewsWithTags(newsId: Int): NewsTags

    @Transaction
    @Query("SELECT * FROM News WHERE category = :category")
    suspend fun getNewsWithCategoryEntities(category: String): List<NewsTags>

    @Transaction
    suspend fun saveNews(news: NewsItem): Boolean {
        if (getNewsByUuid(news.uuid) != null) return false
        insertNews(news.toEntity())
        return true
    }

    @Transaction
    suspend fun allNews(): List<NewsItem> {
        return getAllNewsWithTags().map { newsTags ->
            newsTags.news.toNewsItem(newsTags.tags.map { it.value })
        }
    }

    @Transaction
    suspend fun getNewsWithCategory(category: String): List<NewsItem> {
        return getNewsWithCategoryEntities(category).map { newsTags ->
            newsTags.news.toNewsItem(newsTags.tags.map { it.value })
        }
    }

    @Transaction
    suspend fun addTags(tags: List<String>, newsId: Int): Int {
        var newTagsCount = 0
        for (tagValue in tags) {
            val existingTag = getTagByValue(tagValue)
            val tagId = if (existingTag != null) {
                existingTag.id
            } else {
                val newId = insertTag(TagEntity(value = tagValue)).toInt()
                newTagsCount++
                newId
            }
            insertCrossRef(NewsTagRelation(newsId = newsId, tagId = tagId))
        }
        return newTagsCount
    }


    @Transaction
    suspend fun getTags(newsId: Int): List<String> {
        return getNewsWithTags(newsId).tags.map { it.value }
    }

    @Transaction
    suspend fun getSimilarNews(tags: List<String>): List<NewsItem> {
        val allNews = getAllNewsWithTags()
        val matchingNews = allNews.filter { newsTags ->
            newsTags.tags.any { it.value in tags }
        }
        val formatter = DateTimeFormatter.ISO_DATE
        return matchingNews.sortedByDescending {
            LocalDate.parse(it.news.publishedDate, formatter)
        }.map {
            it.news.toNewsItem(it.tags.map { tag -> tag.value })
        }
    }
}