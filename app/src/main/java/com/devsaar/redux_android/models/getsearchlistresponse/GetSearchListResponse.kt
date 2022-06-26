package com.devsaar.redux_android.models.getsearchlistresponse

data class GetSearchListResponse(
    val `data`: List<GetSearchListData>,
    val message: String,
    val status: Int
)