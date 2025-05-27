package etf.ri.rma.newsfeedapp.network

data class NewsResponse(
    val data: List<NewsDTO>
)

data class NewsDTO(
    val uuid: String,
    val title: String,
    val snippet: String,
    val image_url: String?,
    val category: List<String>,
    val source: String,
    val published_at: String
)
