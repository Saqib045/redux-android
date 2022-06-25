package com.devsaar.redux_android.models.getpostresponse

data class GetPostResponse(
    val `data`: List<Data>,
    val message: String,
    val status: Int
)