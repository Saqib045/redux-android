package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.models.geteventsresponse.GetEventsResponse
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesResponse
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GetListingCategories : ViewModel() {
    private var getListingCategoriesLiveData = MutableLiveData<GetListingCategoriesResponse?>()
    val getListingCategoriesData: LiveData<GetListingCategoriesResponse?> get() = getListingCategoriesLiveData
    init {
        getListingCategoriesLiveData.value=null
    }

    fun getData(repository: Repository) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.getListingCategories()
            if (response.body() != null && response.isSuccessful) {
                getListingCategoriesLiveData.postValue(response.body())
            }
        }
    }
}
