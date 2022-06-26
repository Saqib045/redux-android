package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.models.getlistingcategoriesresponse.GetListingCategoriesResponse
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesResponse
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GetSubCategories  : ViewModel() {
    private var getSubCategoriesLiveData = MutableLiveData<GetSubCategoriesResponse?>()
    val getSubCategoriesData: LiveData<GetSubCategoriesResponse?> get() = getSubCategoriesLiveData
    init {
        getSubCategoriesLiveData.value=null
    }

    fun getData(repository: Repository,categoryId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.getSubCategories(categoryId)
            if (response.body() != null && response.isSuccessful) {
                getSubCategoriesLiveData.postValue(response.body())
            }
        }
    }
}