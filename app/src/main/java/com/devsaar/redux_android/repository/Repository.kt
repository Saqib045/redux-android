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

    suspend fun getListingCategories() =
        apiService.getListingCategories()

    suspend fun getSearchList(what: String?,where: String?) =
        apiService.getSearchList(what,where)

    suspend fun getSubCategories(categoryId: Int) =
        apiService.getSubCategories(categoryId)

}