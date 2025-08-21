package com.example.memento.data.remote.api

import com.example.memento.data.remote.TaskDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface TaskApi {

    @GET("todos")
    suspend fun getTasks(): List<TaskDto>
}

