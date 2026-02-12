package com.akshita.personalassistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData

class TaskViewModel : ViewModel() {

    val tasks = MutableLiveData<MutableList<String>>(mutableListOf())

    fun addTask(task: String) {
        val updatedList = tasks.value
        updatedList?.add(task)
        tasks.value = updatedList
    }
}
