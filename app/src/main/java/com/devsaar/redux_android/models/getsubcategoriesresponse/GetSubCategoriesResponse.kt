package com.devsaar.redux_android.models.getsubcategoriesresponse

data class GetSubCategoriesResponse(
    val `data`: GetSubCategoriesData,
    val message: String,
    val status: Int
)