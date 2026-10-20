package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val userName: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkOneDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Hello, ${uiState.userName}!", style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done", style = MaterialTheme.typography.titleMedium)
        Button(
            onClick = onMarkOneDone,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one done")
        }
    }
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(PlannerUiState("Sarah", 7, 0), onMarkOneDone = {})
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(PlannerUiState("Sarah", 7, 7), onMarkOneDone = {})
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember { mutableStateOf(PlannerUiState("Sarah", 7, 0)) }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkOneDone = {
            if (uiState.doneTasks < uiState.totalTasks) {
                uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
            }
        },
        modifier = Modifier.statusBarsPadding()
    )
}