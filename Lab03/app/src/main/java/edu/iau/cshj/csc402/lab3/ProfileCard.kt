package edu.iau.cshj.csc402.lab3

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme

// Task 1 - the data holder
data class Student(
    val name: String,
    val program: String,
    val gpa: String,
    val email: String,
    val city: String
)

val sampleStudent = Student(
    name = "Sara Al-anazi",
    program = "Computer Science",
    gpa = "4.42",
    email = "sara@iau.edu.sa",
    city = "Jubail"
)

@Composable
fun StudentCard(
    student: Student,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AvatarWithStatus(initials = student.initials())
                Spacer(Modifier.width(12.dp))
                // weight(1f) takes all the leftover width and pushes the GPA to the right edge
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = student.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = student.program,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = student.gpa,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            HorizontalDivider()
            Text(
                text = student.email,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = student.city,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AvatarWithStatus(initials: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
        // Status dot: a surface-coloured ring (outer circle) with the tertiary dot inside it.
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(16.dp)
                .background(MaterialTheme.colorScheme.surface, CircleShape)
                .padding(3.dp)
                .background(MaterialTheme.colorScheme.tertiary, CircleShape)
        )
    }
}

private fun Student.initials(): String =
    name.split(" ").take(2).mapNotNull { it.firstOrNull() }.joinToString("").uppercase()

// Task 7 - two previews of one composable: light and dark.
@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StudentCardPreview() {
    CSC402Lab3Theme {
        Surface {
            StudentCard(student = sampleStudent, modifier = Modifier.padding(16.dp))
        }
    }
}

@Preview(name = "Long name", showBackground = true)
@Composable
private fun StudentCardLongNamePreview() {
    CSC402Lab3Theme {
        Surface {
            StudentCard(
                student = sampleStudent.copy(name = "Abdulrahman Al-Mutairi"),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


@Preview(name = "Font 1.5x", showBackground = true, fontScale = 1.5f)
@Composable
private fun StudentCardLargeFontPreview() {
    CSC402Lab3Theme {
        Surface {
            StudentCard(student = sampleStudent, modifier = Modifier.padding(16.dp))
        }
    }
}
