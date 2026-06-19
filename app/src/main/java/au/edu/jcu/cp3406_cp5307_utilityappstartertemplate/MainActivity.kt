package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate
// ViewModel managing the study timer state (start/pause/reset/duration)
// and motivational quote state fetched via QuoteRepository.

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.theme.CP3406_CP5603UtilityAppStarterTemplateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CP3406_CP5603UtilityAppStarterTemplateTheme {
                UtilityApp()
            }
        }
    }
}

@Composable
fun UtilityApp(viewModel: TimerViewModel = viewModel()) {
    var selectedTab by remember { mutableStateOf("Utility") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Utility") },
                    label = { Text("Utility") },
                    selected = selectedTab == "Utility",
                    onClick = { selectedTab = "Utility" }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = selectedTab == "Settings",
                    onClick = { selectedTab = "Settings" }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                "Utility" -> UtilityScreen(viewModel)
                "Settings" -> SettingsScreen(viewModel)
            }
        }
    }
}

@Composable
fun UtilityScreen(viewModel: TimerViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Smart Study Timer",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(Modifier.height(4.dp))
        Text("Focus Session", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(4.dp))
        Text(
            "Duration: ${viewModel.timerDurationMinutes} min",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(28.dp))

        Text(viewModel.formattedTime(), style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(28.dp))

        Row {
            Button(onClick = {
                if (viewModel.isRunning) viewModel.pauseTimer() else viewModel.startTimer()
            }) {
                Text(if (viewModel.isRunning) "Pause" else "Start")
            }
            Spacer(Modifier.width(12.dp))
            OutlinedButton(onClick = { viewModel.resetTimer() }) {
                Text("Reset")
            }
        }

        Spacer(Modifier.height(36.dp))
        HorizontalDivider()
        Spacer(Modifier.height(20.dp))

        Text("Motivation Boost", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        if (viewModel.isLoadingQuote) {
            CircularProgressIndicator()
        } else {
            Text(
                text = "\"${viewModel.quoteText}\"",
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge
            )
            if (viewModel.quoteAuthor.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(viewModel.quoteAuthor, style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.fetchQuote() }) {
            Text("Get Quote")
        }
    }
}

@Composable
fun SettingsScreen(viewModel: TimerViewModel) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text("Study Timer Duration", style = MaterialTheme.typography.titleMedium)
        Text("${viewModel.timerDurationMinutes} minutes", style = MaterialTheme.typography.titleLarge)

        Slider(
            value = viewModel.timerDurationMinutes.toFloat(),
            onValueChange = { viewModel.setTimerDuration(it.toInt()) },
            valueRange = 5f..60f,
            steps = 10
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("5 min", style = MaterialTheme.typography.bodySmall)
            Text("60 min", style = MaterialTheme.typography.bodySmall)
        }

        HorizontalDivider()

        Text(
            "Changing the duration will reset the timer on the Utility screen.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Preview(showBackground = true)
@Composable
fun UtilityAppPreview() {
    CP3406_CP5603UtilityAppStarterTemplateTheme {
        UtilityApp()
    }
}