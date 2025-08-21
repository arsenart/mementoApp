package com.example.memento.data
import java.util.*
import kotlin.random.Random
import com.example.memento.data.local.db.TaskEntity
import com.example.memento.data.remote.TaskDto
import com.example.memento.domain.Task
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun TaskEntity.toDomain() = Task(
    id          = id,
    description = description,
    urgency     = urgency,
    isDone      = isDone,
    date        = Date(date)
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    description = description,
    urgency = urgency,
    isDone = isDone,
    date = date.time
)



fun TaskDto.toEntity(): TaskEntity = TaskEntity(
    id = id,
    description = title,
    urgency = false,
    isDone = completed,
    date = randomDateNext7Days().time
)





/* --- Domain ↔ DTO (для POST) ---------------------------------------- */


fun TaskDto.toDomain(): Task = Task(
    id = id,
    description = title,
    isDone = completed,
    urgency = false, // JSONPlaceholder не даёт этого — можно захардкодить
    date = randomDateNext7Days()   // можно ставить текущее время
)



fun randomDateNext7Days(): Date {
    val calendar = Calendar.getInstance()
    calendar.add(Calendar.DAY_OF_YEAR, Random.nextInt(0, 8)) // от 0 до 7 дней вперёд
    return calendar.time
}
