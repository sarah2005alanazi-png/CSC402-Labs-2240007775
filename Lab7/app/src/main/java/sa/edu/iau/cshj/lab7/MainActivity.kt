package sa.edu.iau.cshj.lab7

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class StudyTask(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)

data class PlannerUiState(
    val studentName: String = "Student",
    val tasks: List<StudyTask> = emptyList()
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlannerHomeRoute(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

private val sampleTasks = listOf(
    StudyTask(1, "Review Chapter 4", "Data Structures"),
    StudyTask(2, "Solve database exercises", "Database Concepts"),
    StudyTask(3, "Finish Java assignment", "Object-Oriented Programming"),
    StudyTask(4, "Prepare for the quiz", "Mobile Application Programming"),
    StudyTask(5, "Read lecture slides", "Computer Science")
)

@Composable
fun PlannerHomeRoute(modifier: Modifier = Modifier) {
    var tasks by remember { mutableStateOf(sampleTasks) }
    var selectedTask by remember { mutableStateOf<StudyTask?>(null) }

    if (selectedTask == null) {
        PlannerHomeScreen(
            uiState = PlannerUiState(studentName = "Welcome!", tasks = tasks),
            onTaskClick = { id -> selectedTask = tasks.firstOrNull { it.id == id } },
            onDoneChange = { id, done ->
                tasks = tasks.map { task ->
                    if (task.id == id) task.copy(isDone = done) else task
                }
            },
            modifier = modifier
        )
    } else {
        TaskDetailScreen(
            task = selectedTask!!,
            onBackClick = { selectedTask = null },
            modifier = modifier
        )
    }
}

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedCount = uiState.tasks.count { it.isDone }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = uiState.studentName, style = MaterialTheme.typography.headlineSmall)
        Text(
            text = "$completedCount of ${uiState.tasks.size} tasks completed",
            style = MaterialTheme.typography.bodyLarge
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task.id) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { checked -> onDoneChange(task.id, checked) }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = task.title, style = MaterialTheme.typography.titleMedium)
                Text(text = task.course, style = MaterialTheme.typography.bodyMedium)
                if (task.isDone) {
                    Text(text = "Completed", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
fun TaskDetailScreen(
    task: StudyTask,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Task details", style = MaterialTheme.typography.headlineSmall)
        Text("Task: ${task.title}", style = MaterialTheme.typography.titleLarge)
        Text("Course: ${task.course}")
        Text("Status: ${if (task.isDone) "Completed" else "Not completed"}")
        Button(onClick = onBackClick) {
            Text("Back to tasks")
        }
    }
}

@Preview(showBackground = true, name = "TaskItem - Not Done")
@Composable
fun TaskItemNotDonePreview() {
    MaterialTheme {
        Surface {
            TaskItem(
                task = StudyTask(1, "Review Chapter 4", "Data Structures", false),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}

@Preview(showBackground = true, name = "TaskItem - Done")
@Composable
fun TaskItemDonePreview() {
    MaterialTheme {
        Surface {
            TaskItem(
                task = StudyTask(2, "Finish assignment", "Java", true),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}

@Preview(showBackground = true, name = "Planner Home - Five Tasks")
@Composable
fun PlannerHomeScreenPreview() {
    MaterialTheme {
        Surface {
            PlannerHomeScreen(
                uiState = PlannerUiState(studentName = "Welcome!", tasks = sampleTasks),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}
