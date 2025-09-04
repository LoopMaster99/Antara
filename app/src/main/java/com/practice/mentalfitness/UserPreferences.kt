package com.practice.mentalfitness

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class UserPreferences(
    var goals: List<String> = emptyList(),
    var mood: String = "",
    var preferredTime: String = "",
    var remindersEnabled: Boolean = false,
    var age: Int = 25,
    var sleepQuality: String = "",
    var lifestyle: String = ""
)

enum class OnboardingStep {
    GOALS, MOOD, TIME, REMINDERS, BACKGROUND
}

@Composable
fun PersonalizationScreen(navController: NavController) {
    var currentStep by remember { mutableStateOf(OnboardingStep.GOALS) }
    val userPreferences = remember { UserPreferences() }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        when (currentStep) {
            OnboardingStep.GOALS -> GoalsStep(
                onNext = { currentStep = OnboardingStep.MOOD },
                userPreferences = userPreferences
            )
            OnboardingStep.MOOD -> MoodStep(
                onNext = { currentStep = OnboardingStep.TIME },
                userPreferences = userPreferences
            )
            OnboardingStep.TIME -> TimeStep(
                onNext = { currentStep = OnboardingStep.REMINDERS },
                userPreferences = userPreferences
            )
            OnboardingStep.REMINDERS -> ReminderStep(
                onNext = { currentStep = OnboardingStep.BACKGROUND },
                userPreferences = userPreferences
            )
            OnboardingStep.BACKGROUND -> BackgroundInfoStep(
                onFinish = { navController.navigate("progress_tracking")},
                userPreferences = userPreferences
            )
        }
    }
}

@Composable
fun GoalsStep(onNext: () -> Unit, userPreferences: UserPreferences) {
    val options = listOf("Reduce Stress", "Improve Focus", "Better Sleep", "Mindfulness")
    val selectedOptions = remember { mutableStateOf(userPreferences.goals.toMutableList()) }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "What would you like to focus on?",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))

        options.forEach { option ->
            FilterChip(
                selected = selectedOptions.value.contains(option),
                onClick = {
                    if (selectedOptions.value.contains(option)) {
                        selectedOptions.value.remove(option)
                    } else {
                        selectedOptions.value.add(option)
                    }
                    userPreferences.goals = selectedOptions.value
                },
                label = { Text(option) },
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onNext) {
            Text("Next")
        }
    }
}

@Composable
fun MoodStep(onNext: () -> Unit, userPreferences: UserPreferences) {
    val moods = listOf("Happy", "Anxious", "Calm", "Stressed")
    var selectedMood by remember { mutableStateOf(userPreferences.mood) }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "How are you feeling today?",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        moods.forEach { mood ->
            Column(
                modifier = Modifier
                    .padding(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.Start,
                    modifier = Modifier
                        .padding(vertical = 4.dp, horizontal = 8.dp)
                        .clickable {
                            selectedMood = mood
                            userPreferences.mood = mood
                        }
                ) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = null,
                        tint = if (selectedMood == mood) MaterialTheme.colorScheme.primary else Color.Gray
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = mood,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (selectedMood == mood) MaterialTheme.colorScheme.primary else Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onNext) {
            Text("Next")
        }
    }
}

@Composable
fun TimeStep(onNext: () -> Unit, userPreferences: UserPreferences) {
    val times = listOf("Morning", "Afternoon", "Evening")
    var selectedTime by remember { mutableStateOf(userPreferences.preferredTime) }

    Column {
        Text("When do you prefer to use the app?", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        times.forEach { time ->
            Button(
                onClick = {
                    userPreferences.preferredTime = time // Set preference directly
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedTime == time) MaterialTheme.colorScheme.primary else Color.Gray
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(time)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onNext) {
            Text("Next")
        }
    }
}

@Composable
fun ReminderStep(onNext: () -> Unit, userPreferences: UserPreferences) {
    var remindersEnabled by remember { mutableStateOf(userPreferences.remindersEnabled) }

    Column {
        Text("Enable daily reminders?", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Switch(
            checked = remindersEnabled,
            onCheckedChange = {
                remindersEnabled = it
                userPreferences.remindersEnabled = it
            },
            colors = SwitchDefaults.colors(checkedThumbColor = MaterialTheme.colorScheme.primary)
        )

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onNext) {
            Text("Next")
        }
    }
}

@Composable
fun BackgroundInfoStep(onFinish: () -> Unit, userPreferences: UserPreferences) {
    var age by remember { mutableStateOf(userPreferences.age) }
    var sleepQuality by remember { mutableStateOf(userPreferences.sleepQuality) }

    val sleepQualityOptions = listOf("Poor", "Average", "Good", "Excellent")

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text("Tell us a bit about yourself", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Age Input Field
        OutlinedTextField(
            value = age.toString(),
            onValueChange = { age = it.toIntOrNull() ?: age },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Sleep Quality Radio Button Group
        Text("Sleep Quality", style = MaterialTheme.typography.bodyMedium)
        sleepQualityOptions.forEach { quality ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = sleepQuality == quality,
                    onClick = {
                        sleepQuality = quality
                        userPreferences.sleepQuality = quality // Save preference directly
                    }
                )
                Text(text = quality, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Button to complete the step
        Button(
            onClick = onFinish,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Finish")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PersonalizationScreenPreview() {
    MoodStep(onNext = {}, userPreferences = UserPreferences())
}




