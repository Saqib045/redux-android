package com.devsaar.redux_android.models.getlistingcategoriesresponse

data class GetListingCategoriesResponse(
    val `data`: List<GetListingCategoriesData>,
    val message: String,
    val status: Int
)