package com.example.memento.domain

import java.util.Date


data class Task(
    val id:Int=0,
    val urgency:Boolean=false,
    val isDone:Boolean=false,
    val description:String,
    val date: Date =Date()

)

