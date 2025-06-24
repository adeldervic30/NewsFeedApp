package etf.ri.rma.newsfeedapp.model

fun NewsItem.toEntity(): NewsEntity = NewsEntity(
    uuid = this.uuid,
    title = this.title,
    snippet = this.snippet,
    imageUrl = this.imageUrl,
    category = this.category,
    isFeatured = this.isFeatured,
    source = this.source,
    publishedDate = this.publishedDate
)

fun NewsEntity.toNewsItem(tags: List<String>): NewsItem = NewsItem(
    uuid = this.uuid,
    title = this.title,
    snippet = this.snippet,
    imageUrl = this.imageUrl,
    category = this.category,
    isFeatured = this.isFeatured,
    source = this.source,
    publishedDate = this.publishedDate,
    imageTags = ArrayList(tags.map { TagEntity(value = it) })
)