package com.devsaar.redux_android.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.devsaar.redux_android.interfaces.APIService

class Repository(private val apiService: APIService) {
    private val responseLiveData = MutableLiveData<Any>()
    val response: LiveData<Any> get() = responseLiveData

    suspend fun getEvents() =
        apiService.getEvents()

    suspend fun getPostList() =
        apiService.getPostList()

}