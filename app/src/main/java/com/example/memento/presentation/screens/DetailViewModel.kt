package com.example.memento.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.memento.data.repository.TaskRepository
import com.example.memento.domain.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel() {

    private val _task = MutableStateFlow<Task?>(null)
    val task = _task.asStateFlow()

    fun loadTask(id: Int) {
        viewModelScope.launch {
            val entity = repository.getTaskById(id)
            _task.value = entity?.let {
                Task(
                    id = it.id,
                    description = it.description,
                    urgency = it.urgency,
                    isDone = it.isDone
                )
            }
        }
    }

    fun markAsDone() {
        viewModelScope.launch {
            _task.value?.let { currentTask ->

                repository.deleteTaskById(currentTask.id)


                _task.value = null
            }
        }
    }
}

