package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetOffers : ViewModel() {
//    private var getOffersLiveData = MutableLiveData<GetOffersResponse?>()
//    val getOffersData: LiveData<GetOffersResponse?> get() = getOffersLiveData
//    init {
//        getOffersLiveData.value=null
//    }
//
//    fun getData(repository: Repository,categoryId:Int,user_id: Int) {
//        viewModelScope.launch(Dispatchers.IO) {
//            val response = repository.getOffers(categoryId,user_id)
//            if (response.body() != null && response.isSuccessful) {
//                getOffersLiveData.postValue(response.body())
//            }
//        }
//    }
}
