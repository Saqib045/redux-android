package com.devsaar.redux_android.sharedviewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class FilterSharedViewmodel : ViewModel() {
    val what = MutableLiveData<String>()
    val where = MutableLiveData<String>()
    val whatId = MutableLiveData<String>()
    val whereId = MutableLiveData<String>()

    fun setWhat(_what: String, _whatId: String="") {
        what.value = _what
        whatId.value = _whatId
    }

    fun setWhere(_where: String, _whereId: String="") {
        where.value = _where
        whereId.value = _whereId
    }

}