package com.example.memento.presentation.screens


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.memento.data.local.db.TaskEntity
import com.example.memento.data.repository.TaskRepository
import com.example.memento.domain.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks
    init {
        refreshFromNetwork()
        loadTodayTasks()
    }

    fun loadTodayTasks() {
        val today = Date()

        viewModelScope.launch {
            repository.localTasks()
                .map { list -> list.filter { it.date.isSameDay(today) } }
                .collect { _tasks.value = it }
        }
    }


    fun addTask(
        description: String,
        urgency: Boolean = false,
        date: Date = Date()
    ) {
        viewModelScope.launch {
            Log.d("VM", "addTask: запускаем задачу")
            repository.addTask(
                Task(
                    description = description,
                    urgency     = urgency,
                    date        = date
                )
            )
            repository.refreshFromNetwork()
        }
    }
    fun refreshFromNetwork() {
        viewModelScope.launch {
            repository.refreshFromNetwork()
        }
    }

}


private fun Date.isSameDay(other: Date): Boolean =
    Calendar.getInstance().run {
        time = this@isSameDay
        val y = get(Calendar.YEAR)
        val d = get(Calendar.DAY_OF_YEAR)
        time = other
        y == get(Calendar.YEAR) && d == get(Calendar.DAY_OF_YEAR)
    }

