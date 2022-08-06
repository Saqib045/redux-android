package com.devsaar.redux_android.models.getsearchlistresponse

import com.devsaar.redux_android.models.getsubcategoriesresponse.SubCategoriesData

data class GetSearchListResponse(
    val `data`: List<SubCategoriesData>?,
    val message: String,
    val status: Int
)