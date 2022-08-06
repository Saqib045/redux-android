package com.devsaar.redux_android.models.getfilterlistingresponse

data class GetFilterListingData(
    val what: List<What>,
    val `where`: List<What>
)