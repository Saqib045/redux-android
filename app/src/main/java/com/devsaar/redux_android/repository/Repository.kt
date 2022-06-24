package com.devsaar.redux_android.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.devsaar.redux_android.interfaces.APIService

class Repository(private val apiService: APIService) {
    private val responseLiveData = MutableLiveData<Any>()
    val response: LiveData<Any> get() = responseLiveData

//    suspend fun getCategories() =
//        apiService.getCategories()
//
//    suspend fun getOffers(categoryId:Int,user_id: Int) =
//        apiService.getOffers(categoryId,user_id)


}