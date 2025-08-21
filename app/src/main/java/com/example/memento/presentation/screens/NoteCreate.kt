package com.example.memento.presentation.screens

import android.app.DatePickerDialog                // <- Android-диалог, а не Compose-версию
import android.content.Context
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.memento.presentation.navigation.BottomNavigationItem
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteCreate(
    list: List<BottomNavigationItem>,
    navController: NavController,
    dashboardViewModel: DashboardViewModel = hiltViewModel(),
    viewModel: NoteCreateViewModel = hiltViewModel()
) {
    val description = viewModel.description
    val urgency     = viewModel.urgency
    val date        = viewModel.date



    val dateFormatter = remember {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("add Task") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Top
        ) {

            TextField(
                value = description,
                onValueChange = viewModel::onDescriptionChange,
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))


            OutlinedTextField(
                value = dateFormatter.format(date),
                onValueChange = { /* read-only */ },
                readOnly = true,
                label = { Text("date") },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Выбрать дату",
                        modifier = Modifier.clickable {
                            showDatePicker(context, date) { picked ->
                                viewModel.onDateChange(picked)
                            }
                        }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        showDatePicker(context, date) { picked ->
                            viewModel.onDateChange(picked)
                        }
                    }
            )

            Spacer(Modifier.height(16.dp))


            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = urgency,
                    onCheckedChange = viewModel::onUrgencyChange
                )
                Text("urgent")
            }

            Spacer(Modifier.height(24.dp))


            Button(
                onClick = {
                    if (description.isNotBlank()) {
                        dashboardViewModel.addTask(
                            description = description,
                            urgency = urgency,
                            date = date
                        )
                        Log.d("UI", "Save clicked with desc=$description, urgent=$urgency")

                        dashboardViewModel.refreshFromNetwork()
                        viewModel.reset()
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("save")
            }
        }
    }
}


private fun showDatePicker(
    context: Context,
    initialDate: Date,
    onDateSelected: (Date) -> Unit
) {
    val cal = Calendar.getInstance().apply { time = initialDate }
    DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val pickedCal = Calendar.getInstance().apply {
                set(year, month, dayOfMonth)
            }
            onDateSelected(pickedCal.time)
        },
        cal.get(Calendar.YEAR),
        cal.get(Calendar.MONTH),
        cal.get(Calendar.DAY_OF_MONTH)
    ).show()
}
