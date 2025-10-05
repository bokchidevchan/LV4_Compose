package com.bokchi.lv4_compose.mvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    // LiveData로 상태 관리
    private val _count = MutableLiveData(0)
    val count: LiveData<Int> = _count

    fun increase() {
        _count.value = (_count.value ?: 0) + 1
    }

    fun decrease() {
        _count.value = (_count.value ?: 0) - 1
    }
}
