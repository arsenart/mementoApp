package com.example.memento.presentation.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class NoteCreateViewModel @Inject constructor() : ViewModel() {

    var description by mutableStateOf("")
        private set

    var urgency by mutableStateOf(false)
        private set

    var date by mutableStateOf(Date())
        private set

    fun onDescriptionChange(newDescription: String) {
        description = newDescription
    }

    fun onUrgencyChange(isUrgent: Boolean) {
        urgency = isUrgent
    }

    fun onDateChange(newDate: Date) {
        date = newDate
    }

    fun reset() {
        description = ""
        urgency = false
        date = Date()
    }
}
