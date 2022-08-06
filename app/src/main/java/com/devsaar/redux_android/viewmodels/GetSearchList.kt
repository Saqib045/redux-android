package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.models.getsearchlistresponse.GetSearchListResponse
import com.devsaar.redux_android.models.getsubcategoriesresponse.GetSubCategoriesResponse
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GetSearchList : ViewModel() {
    private var getSearchListLiveData = MutableLiveData<GetSearchListResponse?>()
    val geGetSearchListData: LiveData<GetSearchListResponse?> get() = getSearchListLiveData

    init {
        getSearchListLiveData.value = null
    }

    fun getData(repository: Repository,what: Int,where: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.getSearchList(what,where)
            if (response.body() != null && response.isSuccessful) {
                getSearchListLiveData.postValue(response.body())
            }
        }
    }
}