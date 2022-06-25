package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetPostList : ViewModel() {
//    private var getPostsLiveData = MutableLiveData<GetOffersResponse?>()
//    val getPostsData: LiveData<GetOffersResponse?> get() = getOffersLiveData
//    init {
//        getPostsLiveData.value=null
//    }
//
//    fun getData(repository: Repository) {
//        viewModelScope.launch(Dispatchers.IO) {
//            val response = repository.getPostList()
//            if (response.body() != null && response.isSuccessful) {
//                getPostsLiveData.postValue(response.body())
//            }
//        }
//    }
}
