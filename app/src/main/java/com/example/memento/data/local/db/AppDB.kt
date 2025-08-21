package com.example.memento.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

import com.example.memento.data.local.dao.TaskDao;
import com.example.memento.data.local.db.TaskEntity

@Database(
        entities = [TaskEntity::class],
        version = 1,
        exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDB : RoomDatabase() {
    abstract fun taskDao():TaskDao
}
