package com.example.memento.data.repository

import android.util.Log
import com.example.memento.data.local.dao.TaskDao
import com.example.memento.data.local.db.TaskEntity
import com.example.memento.data.remote.TaskDto
import com.example.memento.data.remote.api.TaskApi
import com.example.memento.data.toDomain
import com.example.memento.data.toEntity
import com.example.memento.domain.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Calendar
import java.util.Date
import javax.inject.Inject


class TaskRepository @Inject constructor(
    private val dao: TaskDao,
    private val api: TaskApi
) {
    suspend fun getTaskById(id: Int): Task? =
        dao.getTaskById(id)?.toDomain()


    suspend fun deleteTaskById(id: Int) =
        dao.deleteById(id)


    fun localTasks(): Flow<List<Task>> =
        dao.getAllTasks().map { it.map(TaskEntity::toDomain) }


    suspend fun refreshFromNetwork() = runCatching {
        val remote = api.getTasks()
        dao.replaceAll(remote.map(TaskDto::toEntity))
    }



    suspend fun addTask(task: Task) {
        val entity = task.toEntity()
        dao.insert(entity)
    }




    fun tasksByDate(day: Date): Flow<List<Task>> {
        val start = day.startOfDayMillis()
        val end = day.endOfDayMillis()
        return dao.getTasksByDate(start, end)
            .map { list -> list.map(TaskEntity::toDomain) }
    }

    private fun Date.startOfDayMillis(): Long =
        Calendar.getInstance().apply {
            time = this@startOfDayMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    private fun Date.endOfDayMillis(): Long =
        Calendar.getInstance().apply {
            time = this@endOfDayMillis
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis




}

