package etf.ri.rma.newsfeedapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.thenewsapi.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val newsApi: NewsApiService = retrofit.create(NewsApiService::class.java)
}
