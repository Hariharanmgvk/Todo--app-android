package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.ui.theme.TODOAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TODOAPPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",

                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String) {

    var task by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<String>()) }
    var completedTasks by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "📋 Task Manager", fontSize = 24.sp)
        Text(text = "Active Task:${tasks.size}")
        Text(text = "completed Task : ${completedTasks.size}")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = task,
            onValueChange = { task = it },
            label = { Text("Enter a task") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            if (task.isNotBlank()) {
                tasks = tasks + task
                task = ""
            }
        }) {
            Text("Add Task")
        }

        Spacer(modifier = Modifier.height(16.dp))

        tasks.forEach { item ->
            Row {
                Checkbox(
                    checked = false,
                    onCheckedChange = {
                        completedTasks = completedTasks + item
                        tasks = tasks - item
                    }
                )
                Text(text = item, Modifier.weight(1f))
                Button(onClick = {tasks = tasks - item}) { Text("Delete")}
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Completed Tasks", fontSize = 20.sp)

        completedTasks.forEach { item ->
            Row {
                Checkbox(
                    checked = true,
                    onCheckedChange = { }
                )
                Text(text = item)
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TODOAPPTheme {
        Greeting("Android")
    }
}