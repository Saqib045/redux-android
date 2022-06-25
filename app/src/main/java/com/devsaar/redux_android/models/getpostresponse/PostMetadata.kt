package com.devsaar.redux_android.models.getpostresponse

data class PostMetadata(
    val meta_id: Int,
    val meta_key: String,
    val meta_value: MetaValue,
    val post_id: Int
)