package etf.ri.rma.newsfeedapp.data.network.api

import etf.ri.rma.newsfeedapp.data.APIToken
import retrofit2.http.GET
import retrofit2.http.Query
import etf.ri.rma.newsfeedapp.dto.ImagaWebServiceDTO
import retrofit2.http.Header

interface ImagaApiService {

    @GET("v2/tags")
    suspend fun getTags(
        @Query("image_url") imageUrl: String,
        @Header("Authorization") auth: String = APIToken.getImaggaToken()
    ): ImagaWebServiceDTO
}