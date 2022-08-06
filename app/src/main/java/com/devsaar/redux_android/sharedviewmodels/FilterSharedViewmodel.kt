package com.devsaar.redux_android.sharedviewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class FilterSharedViewmodel : ViewModel() {
    val what = MutableLiveData<String>()
    val where = MutableLiveData<String>()
    val whatId = MutableLiveData<Int>()
    val whereId = MutableLiveData<Int>()

    fun setWhat(_what: String, _whatId: Int) {
        what.value = _what
        whatId.value = _whatId
    }

    fun setWhere(_where: String, _whereId: Int) {
        where.value = _where
        whereId.value = _whereId
    }

}