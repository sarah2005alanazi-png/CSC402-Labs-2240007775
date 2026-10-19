package edu.iau.cshj.csc402.lab3

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme


private val sampleStudents = listOf(
    Student("Sara Al-Qahtani", "Computer Science", "4.42", "sara@iau.edu.sa", "Jubail"),
    Student("Noura Al-Harbi", "Information Technology", "4.10", "noura@iau.edu.sa", "Dammam"),
    Student("Lama Al-Dosari", "Computer Science", "3.85", "lama@iau.edu.sa", "Khobar"),
    Student("Reem Al-Otaibi", "Software Engineering", "4.67", "reem@iau.edu.sa", "Jubail"),
    Student("Abdulrahman Al-Mutairi", "Cyber Security", "3.92", "abdulrahman@iau.edu.sa", "Dammam"),
    Student("Maha Al-Shehri", "Data Science", "4.25", "maha@iau.edu.sa", "Al-Ahsa")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Students") }) }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            // Header: title on the left, count on the right
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Class list",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${sampleStudents.size} students",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sampleStudents) { student ->
                    StudentCard(student = student)
                }
            }
        }
    }
}

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StudentListScreenPreview() {
    CSC402Lab3Theme {
        StudentListScreen()
    }
}
