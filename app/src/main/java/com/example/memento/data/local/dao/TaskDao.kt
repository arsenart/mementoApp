package com.example.memento.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.memento.data.local.db.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao
{
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task:TaskEntity)

    @Delete
    suspend fun delete(task: TaskEntity)

    @Update
    suspend fun update(task: TaskEntity)

    @Query("SELECT * FROM tasks WHERE id = :id LIMIT 1")
    suspend fun getTaskById(id: Int): TaskEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<TaskEntity>)
    @Query("DELETE FROM tasks")
    suspend fun  clearTasksTable()

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT * FROM tasks WHERE date BETWEEN :start AND :end")
    fun getTasksByDate(start: Long, end: Long): Flow<List<TaskEntity>>
    @Transaction
    suspend fun replaceAll(list: List<TaskEntity>) {
        clearTasksTable()
        insertAll(list)
    }
    @Query("SELECT * FROM tasks WHERE isSynced = 0")
    suspend fun getUnsentTasks(): List<TaskEntity>

    @Update
    suspend fun updateTask(task: TaskEntity)

}



