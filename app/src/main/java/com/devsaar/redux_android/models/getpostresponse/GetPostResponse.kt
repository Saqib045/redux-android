package com.devsaar.redux_android.models.getpostresponse

data class GetPostResponse(
    val `data`: GetPostData,
    val message: String,
    val status: Int
)