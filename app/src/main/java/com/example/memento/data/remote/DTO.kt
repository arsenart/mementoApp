package com.example.memento.data.remote

import com.example.memento.domain.Task
import java.util.Date

/* data/remote/dto/TaskDto.kt */
data class TaskDto(
    val id: Int,
    val title: String,
    val completed: Boolean
)
