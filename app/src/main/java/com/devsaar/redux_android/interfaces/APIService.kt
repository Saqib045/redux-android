package com.devsaar.redux_android.interfaces


import com.devsaar.redux_android.models.apireponse.ApiResponse
import com.devsaar.redux_android.models.geteventsresponse.GetEventsResponse
import com.devsaar.redux_android.models.getfilterlistingresponse.GetFilterListingResponse
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesResponse
import com.devsaar.redux_android.models.getpostresponse.GetPostResponse
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListResponse
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesResponse
import retrofit2.Response
import retrofit2.http.*

interface APIService {

    @FormUrlEncoded
    @POST("getSearchList")
    suspend fun getSearchList(
        @Field("what") what: String,
        @Field("where") where: String,
        @Field("per_page") per_page: Int,
        @Field("page") page: Int
    ): Response<GetSearchListResponse>

    @FormUrlEncoded
    @POST("getSubCategories")
    suspend fun getSubCategories(
        @Field("cat_id") categoryId: Int,
        @Field("per_page") per_page: Int,
        @Field("page") page: Int
    ): Response<GetSubCategoriesResponse>

    @POST("getListingCategories")
    suspend fun getListingCategories(

    ): Response<GetListingCategoriesResponse>

    @FormUrlEncoded
    @POST("getEvents")
    suspend fun getEvents(
        @Field("per_page") per_page: Int,
        @Field("page") page: Int
    ): Response<GetEventsResponse>

    @FormUrlEncoded
    @POST("getPostList")
    suspend fun getPostList(
        @Field("per_page") per_page: Int,
        @Field("page") page: Int
    ): Response<GetPostResponse>


    @FormUrlEncoded
    @POST("addUserOffer")
    suspend fun addUserOffer(
        @Field("user_id") user_id: Int,
        @Field("offer_id") offer_id: Int
    ): Response<ApiResponse>

    @POST("getFilterlisting")
    suspend fun getFilterListing(

    ): Response<GetFilterListingResponse>
}