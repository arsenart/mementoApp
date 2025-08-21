package com.example.memento.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date


@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val description: String,
    val urgency: Boolean= false,
    val isDone: Boolean,
    val date: Long,
    val isSynced: Boolean = false
)



