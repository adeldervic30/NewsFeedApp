package etf.ri.rma.newsfeedapp.network

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top")
    suspend fun getTopStoriesByCategory(
        @Query("api_token") apiKey: String,
        @Query("category") category: String
    ): NewsResponse
}
