package com.example.memento.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.memento.presentation.navigation.BottomNavigationItem
import com.example.memento.presentation.navigation.Routes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Detail(
    list: List<BottomNavigationItem>,
    navController: NavController,
    taskId: Int,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val taskState by viewModel.task.collectAsState()

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    taskState?.let { task ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Task Detail", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Description: ${task.description}")
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Urgency: ${if (task.urgency) "High" else "Normal"}")
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Done: ${if (task.isDone) "Yes" else "No"}")
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                viewModel.markAsDone()
                navController.popBackStack()
            }) {
                Text(text = "Mark as Done")
            }
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Back")
            }
        }
    } ?: run {

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}