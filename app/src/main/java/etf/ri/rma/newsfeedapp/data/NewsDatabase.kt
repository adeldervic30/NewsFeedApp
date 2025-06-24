package etf.ri.rma.newsfeedapp.data


import androidx.room.RoomDatabase
import androidx.room.Database
import etf.ri.rma.newsfeedapp.model.NewsEntity
import etf.ri.rma.newsfeedapp.model.TagEntity
import etf.ri.rma.newsfeedapp.model.NewsTagRelation

@Database(
    entities = [NewsEntity::class, TagEntity::class, NewsTagRelation::class],
    version = 1
)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun savedNewsDAO(): SavedNewsDAO
}