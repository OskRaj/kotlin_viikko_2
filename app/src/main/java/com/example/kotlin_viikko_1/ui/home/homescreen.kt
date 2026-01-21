package com.example.kotlin_viikko_1.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlin_viikko_1.domain.Task

@Composable
fun HomeScreen(
    viewModel: TaskViewModel = viewModel()
) {
    val tasks = viewModel.tasks
    var newTaskTitle by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Minun Tehtävälista",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        /* --- Uuden tehtävän lisäys --- */
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = newTaskTitle,
                onValueChange = { newTaskTitle = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Uusi tehtävä") }
            )

            Button(onClick = {
                if (newTaskTitle.isNotBlank()) {
                    viewModel.addTask(
                        Task(
                            id = tasks.size + 1,
                            title = newTaskTitle,
                            description = "",
                            priority = 1,
                            dueDate = "2026-02-01",
                            done = false
                        )
                    )
                    newTaskTitle = ""
                }
            }) {
                Text("Lisää")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        /* --- Filter & sort --- */
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { viewModel.filterByDone(true) }) {
                Text("Vain valmiit")
            }

            Button(onClick = { viewModel.sortByDueDate() }) {
                Text("Sorteeraa")
            }

            Button(onClick = { viewModel.resetTasks() }) {
                Text("Reset")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* --- Tehtävälista --- */
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tasks) { task ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = task.done,
                        onCheckedChange = {
                            viewModel.toggleDone(task.id)
                        }
                    )

                    Text(
                        text = task.title,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp)
                    )

                    Button(onClick = {
                        viewModel.removeTask(task.id)
                    }) {
                        Text("Poista")
                    }
                }
            }
        }
    }
}
