package com.example.memento.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.memento.domain.Task
import com.example.memento.presentation.navigation.BottomNavigationItem
import com.example.memento.presentation.navigation.Routes
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun Schedule(
    list: List<BottomNavigationItem>,
    navController: NavController,
    viewModel: ScheduleViewModel = hiltViewModel()
) {
    val selectedDate by viewModel.selectedDate.collectAsState()
    val tasksForDay by viewModel.tasksForSelectedDate.collectAsState()
    val daysAhead = remember { (0..10).map { offsetDays(it) } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {

        LazyRow {
            items(daysAhead) { date ->
                val isSelected = date.sameDay(selectedDate)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .background(
                            if (isSelected) Color.Red else Color.Transparent,
                            MaterialTheme.shapes.small
                        )
                        .padding(8.dp)
                        .clickable { viewModel.onDateSelected(date) }
                ) {
                    Text(
                        text = formatDayNumberEn(date),
                        color = if (isSelected) Color.White else Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = formatDayOfWeekEn(date),
                        color = if (isSelected) Color.White else Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))


        LazyColumn {
            item {
                Text(
                    text = formatFullDateEn(selectedDate),
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            if (tasksForDay.isEmpty()) {
                item {
                    Text("No tasks", color = Color.Gray, modifier = Modifier.padding(8.dp))
                }
            } else {
                items(tasksForDay) { task ->
                    TaskCard(task, navController)
                }
            }
        }
    }
}



fun offsetDays(days: Int): Date = Calendar.getInstance().apply {
    add(Calendar.DAY_OF_YEAR, days)
}.time

fun formatDayNumberEn(date: Date): String =
    SimpleDateFormat("d", Locale.ENGLISH).format(date)

fun formatDayOfWeekEn(date: Date): String =
    SimpleDateFormat("EEE", Locale.ENGLISH).format(date)

fun formatFullDateEn(date: Date): String {val today = Calendar.getInstance()
    val tomorrow = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }
    val dateCal = Calendar.getInstance().apply { time = date }

    return buildString {
        // 1. «5 Mar 2025»
        val formatter = SimpleDateFormat("d MMM yyyy", Locale.ENGLISH)
        append(formatter.format(date))

        // 2. « · today » / « · tomorrow »
        when {
            // сравниваем только день-год
            today.get(Calendar.YEAR) == dateCal.get(Calendar.YEAR) &&
                    today.get(Calendar.DAY_OF_YEAR) == dateCal.get(Calendar.DAY_OF_YEAR) -> {
                append(" · today")
            }

            tomorrow.get(Calendar.YEAR) == dateCal.get(Calendar.YEAR) &&
                    tomorrow.get(Calendar.DAY_OF_YEAR) == dateCal.get(Calendar.DAY_OF_YEAR) -> {
                append(" · tomorrow")
            }
        }

        // 3. « · Wednesday»
        val dayFormatter = SimpleDateFormat("EEEE", Locale.ENGLISH)
        append(" · ")
        append(dayFormatter.format(date))
    } }          // как было раньше

fun Date.sameDay(other: Date): Boolean =
    Calendar.getInstance().run {
        time = this@sameDay
        val y = get(Calendar.YEAR)
        val d = get(Calendar.DAY_OF_YEAR)
        time = other
        y == get(Calendar.YEAR) && d == get(Calendar.DAY_OF_YEAR)
    }
@Composable
fun TaskCard(task: Task, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable {
                navController.navigate(
                    Routes.Detail.createRote(task.id)
                )
            }
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(task.description, color = Color.White)
            if (task.urgency) {
                Text("URGENT", color = Color.Red, fontSize = 12.sp)
            }
        }
    }
}
