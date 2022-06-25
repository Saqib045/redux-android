package com.devsaar.redux_android.models.geteventsresponse

data class GetEventsResponse(
    val `data`: List<GetEventsData>,
    val message: String,
    val status: Int
)