package etf.ri.rma.newsfeedapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Ignore

@Entity(tableName = "News",
    indices = [Index(value = ["uuid"], unique = true)]
)
data class NewsEntity(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var uuid: String = "",
    var title: String = "",
    var snippet: String = "",
    var imageUrl: String? = null,
    var category: String = "",
    var isFeatured: Boolean = false,
    var source: String = "",
    var publishedDate: String = "",
    @Ignore var tags: List<TagEntity> = emptyList()
)


@Entity(tableName = "Tags")
data class TagEntity(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    val value: String
)

@Entity(
    tableName = "NewsTags",
    primaryKeys = ["newsId", "tagId"],
    foreignKeys = [
        ForeignKey(entity = NewsEntity::class, parentColumns = ["id"], childColumns = ["newsId"]),
        ForeignKey(entity = TagEntity::class, parentColumns = ["id"], childColumns = ["tagId"])
    ]
)

data class NewsTagRelation(
    val newsId: Int,
    val tagId: Int
)