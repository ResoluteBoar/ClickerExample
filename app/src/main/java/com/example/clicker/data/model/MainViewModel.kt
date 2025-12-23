package com.example.clicker.data.model

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.core.content.edit


class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = application.getSharedPreferences("main", Context.MODE_PRIVATE)
    private val _count = MutableLiveData<Int>()
    val count: LiveData<Int> = _count

    val isUsedX2 = MutableLiveData<Boolean>()
    val isUsedX5 = MutableLiveData<Boolean>()
    val isUsedX25 = MutableLiveData<Boolean>()

    private val _multiple = MutableLiveData<Int>()

    init {
        val savedCount = preferences.getInt("count", 0)
        val savedMultiple = preferences.getInt("multiple", 1)

        _count.value = savedCount
        _multiple.value = savedMultiple

        val savedUsedX2 = preferences.getBoolean("usedX2", false)
        val savedUsedX5 = preferences.getBoolean("usedX5", false)
        val savedUsedX25 = preferences.getBoolean("usedX25", false)

        isUsedX2.value = savedUsedX2
        isUsedX5.value = savedUsedX5
        isUsedX25.value = savedUsedX25
    }

    fun plus() {
        val newValue = (_count.value ?: 0) + 1*(_multiple.value ?: 0)
        _count.value = newValue
        preferences.edit { putInt("count", newValue) }
    }

    fun buyMultiple(multiple:Int,cost:Int,isUsed: MutableLiveData<Boolean>): Boolean{
        if ((_count.value ?:0) > cost){
            val newMultiple = multiple
            _multiple.value = newMultiple
            val newCount= (_count.value ?: 0) - cost
            _count.value = newCount
            isUsed.value = true
            preferences.edit {
                putInt("count", newCount)
                putInt("multiple",newMultiple)
                putBoolean("usedX2", isUsedX2.value!!)
                putBoolean("usedX5", isUsedX5.value!!)
                putBoolean("usedX25", isUsedX25.value!!)
            }

            return true
            }
        else{
            return false
        }
    }
    fun reset(){
        preferences.edit {
            _count.value = 0
            _multiple.value = 1
            isUsedX2.value = false
            isUsedX5.value = false
            isUsedX25.value = false
            putInt("count", 0)
            putInt("multiple",0)
            putBoolean("usedX2", false)
            putBoolean("usedX5", false)
            putBoolean("usedX25", false)
        }
    }
}