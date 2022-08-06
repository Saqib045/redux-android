package com.devsaar.redux_android.models.getfilterlistingresponse

data class GetFilterListingResponse(
    val `data`: GetFilterListingData,
    val message: String,
    val status: Int
)