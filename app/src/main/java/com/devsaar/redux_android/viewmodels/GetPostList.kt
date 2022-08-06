package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.models.getpostresponse.GetPostResponse
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetPostList : ViewModel() {
    private var getPostsLiveData = MutableLiveData<GetPostResponse?>()
    val getPostsData: LiveData<GetPostResponse?> get() = getPostsLiveData
    init {
        getPostsLiveData.value=null
    }

    fun getData(repository: Repository,per_page: Int,page: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.getPostList(per_page,page)
            if (response.body() != null && response.isSuccessful) {
                getPostsLiveData.postValue(response.body())
            }
        }
    }
}
