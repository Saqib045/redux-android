package com.devsaar.redux_android.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.devsaar.redux_android.interfaces.APIService

class Repository(private val apiService: APIService) {
    private val responseLiveData = MutableLiveData<Any>()
    val response: LiveData<Any> get() = responseLiveData

    suspend fun getEvents(per_page: Int,page: Int) =
        apiService.getEvents(per_page,page)

    suspend fun getPostList(per_page: Int,page: Int) =
        apiService.getPostList(per_page,page)

    suspend fun getListingCategories() =
        apiService.getListingCategories()

    suspend fun getSearchList(what: String,where: String,per_page: Int,page: Int) =
        apiService.getSearchList(what,where,per_page,page)

    suspend fun getSubCategories(categoryId: Int,per_page: Int,page: Int) =
        apiService.getSubCategories(categoryId,per_page,page)

}