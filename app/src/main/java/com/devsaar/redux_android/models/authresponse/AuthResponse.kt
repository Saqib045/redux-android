package com.devsaar.redux_android.models.authresponse

data class AuthResponse(
    val `data`: AuthData,
    val message: String,
    val status: Int
)