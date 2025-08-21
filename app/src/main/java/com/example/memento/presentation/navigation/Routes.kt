package com.example.memento.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(val route:String) {
    @Serializable
   data object Dashboard :Routes("Dashboard")
    @Serializable
   data object Detail:Routes("Detail/{taskId}")
    {
       fun createRote(taskId:Int) = "Detail/$taskId"
   }
    @Serializable
    data object NoteEditor:Routes("NoteEditor")
    @Serializable
    data object Settings:Routes("Settings")
    @Serializable
    data object Schedule:Routes("Schedule")

}