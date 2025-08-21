package com.example.memento

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.memento.presentation.alarm.createNotificationChannel
import com.example.memento.presentation.alarm.scheduleAlarm
import com.example.memento.presentation.navigation.AppRouter
import com.example.memento.presentation.screens.SettingsViewModel
import com.example.memento.presentation.theme.MementoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val darkMode by settingsViewModel.darkMode.collectAsState()

            MementoTheme(darkTheme = darkMode) {
                AppRouter()
            }
        }
        createNotificationChannel(this)
        val triggerTime =System.currentTimeMillis()+100
        scheduleAlarm(this,triggerTime)
    }
}
