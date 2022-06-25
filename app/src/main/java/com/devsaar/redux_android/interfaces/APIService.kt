package com.devsaar.redux_android.interfaces


import com.devsaar.redux_android.models.apireponse.ApiResponse
import com.devsaar.redux_android.models.geteventsresponse.GetEventsResponse
import retrofit2.Response
import retrofit2.http.*

interface APIService {





    @FormUrlEncoded
    @POST("changePassword")
    suspend fun changePassword(
        @Field("email") email: String,
        @Field("new_password") newPassword: String
    ): Response<ApiResponse>
//
//
//    @FormUrlEncoded
//    @POST("updateProfile")
//    suspend fun updateProfile(
//        @Field("user_id") user_id: Int,
//        @Field("name") name: String,
//        @Field("profile_pic") profile_pic: String,
//        @Field("gender") gender: String,
//        @Field("dob") dob: String,
//        @Field("phone_number") phone_number: String,
//        @Field("email") email: String,
//    ): Response<AuthResponse>
//
//
//    @FormUrlEncoded
//    @POST("getOffers")
//    suspend fun getOffers(
//        @Field("category_id") category_id: Int,
//        @Field("user_id") user_id: Int
//    ): Response<GetOffersResponse>
//
//
    @POST("getEvents")
    suspend fun getEvents(

    ): Response<GetEventsResponse>

    @POST("getPostList")
    suspend fun getPostList(

    ): Response<GetEventsResponse>

    @FormUrlEncoded
    @POST("addUserOffer")
    suspend fun addUserOffer(
        @Field("user_id") user_id: Int,
        @Field("offer_id") offer_id: Int
    ): Response<ApiResponse>


}