package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetCategories : ViewModel() {
//    private var getCategoriesLiveData = MutableLiveData<GetCategoriesResponse?>()
//    val getCategoriesData: LiveData<GetCategoriesResponse?> get() = getCategoriesLiveData
////    init {
////        getServicesLiveData.value=null
////    }
//
//    fun getData(repository: Repository) {
//        viewModelScope.launch(Dispatchers.IO) {
//            val response = repository.getCategories()
//            if (response.body() != null && response.isSuccessful) {
//                getCategoriesLiveData.postValue(response.body())
//            }
//        }
//    }
}
