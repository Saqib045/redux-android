package com.devsaar.redux_android.models.getsubcategoriesresponse

data class GetSubCategoriesData(
    val current_page: Int,
    val `data`: List<SubCategoriesData>?,
    val first_page_url: String?,
    val from: Int,
    val last_page: Int,
    val last_page_url: String?,
    val links: List<GetSubCategoriesLink>?,
    val next_page_url: String?,
    val path: String?,
    val per_page: Int,
    val prev_page_url: String?,
    val to: Int,
    val total: Int
)