package com.example.memento

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.memento.data.local.DataStoreManager
import com.example.memento.data.local.dao.TaskDao
import com.example.memento.data.local.db.AppDB
import com.example.memento.data.remote.api.TaskApi
import com.example.memento.data.repository.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDB {
        return Room.databaseBuilder(
            app,
            AppDB::class.java,
            "tasks-db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideTaskDao(db: AppDB): TaskDao {
        return db.taskDao()
    }

    @Provides
    @Singleton
    fun provideTaskRepository(
        taskDao: TaskDao,
        taskApi: TaskApi
    ): TaskRepository =
        TaskRepository(taskDao, taskApi)

    @Provides
    @Singleton
    fun provideDataStoreManager(@ApplicationContext context: Context): DataStoreManager {
        return DataStoreManager(context)
    }

}