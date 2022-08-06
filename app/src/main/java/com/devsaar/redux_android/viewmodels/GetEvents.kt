package com.devsaar.redux_android.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsaar.redux_android.models.geteventsresponse.GetEventsResponse
import com.devsaar.redux_android.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetEvents : ViewModel() {
    private var getEventsLiveData = MutableLiveData<GetEventsResponse?>()
    val getEventsData: LiveData<GetEventsResponse?> get() = getEventsLiveData
    init {
        getEventsLiveData.value=null
    }

    fun getData(repository: Repository,per_page: Int,page: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.getEvents(per_page,page)
            if (response.body() != null && response.isSuccessful) {
                getEventsLiveData.postValue(response.body())
            }
        }
    }
}
