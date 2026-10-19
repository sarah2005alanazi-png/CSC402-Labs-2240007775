package edu.iau.cshj.csc402.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

// One tab per task so every screen can be run and screenshotted from a single app.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val titles = listOf("T6 Welcome", "T7 ID Card", "T8 Counter", "T9 Greeting", "T10 Courses", "T11 Tasks")
                var selected by remember { mutableIntStateOf(0) }

                Scaffold(
                    topBar = {
                        PrimaryScrollableTabRow(
                            selectedTabIndex = selected,
                            modifier = Modifier.statusBarsPadding()
                        ) {
                            titles.forEachIndexed { i, title ->
                                Tab(
                                    selected = selected == i,
                                    onClick = { selected = i },
                                    text = { Text(title) }
                                )
                            }
                        }
                    }
                ) { padding ->
                    Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                        when (selected) {
                            0 -> WelcomeScreen()
                            1 -> StudentIdScreen()
                            2 -> AttendanceCounter()
                            3 -> GreetingCard()
                            4 -> CourseListScreen()
                            else -> TaskTrackerScreen()
                        }
                    }
                }
            }
        }
    }
}