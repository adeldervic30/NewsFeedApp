package etf.ri.rma.newsfeedapp.network

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v2/top-headlines")
    suspend fun getTopStoriesByCategory(
        @Query("api_token") apiKey: String,
        @Query("categories") category: String,
        @Query("locale") locale: String = "hr",
        @Query("limit") limit: Int = 3
    ): NewsResponse
}
