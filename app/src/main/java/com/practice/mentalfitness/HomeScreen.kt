package com.practice.mentalfitness

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.practice.mentalfitness.ui.theme.MentalFitnessTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(color = MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Good Morning!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground, // Dark text for better readability
            modifier = Modifier
                .padding(top = 32.dp, start = 16.dp)
        )
        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface, // Dark icon color
            modifier = Modifier
                .padding(start = 16.dp, top = 8.dp) // Aligns with text and adds spacing
                .size(24.dp) // Adjust icon size for consistency
        )

        Spacer(modifier = Modifier.height(16.dp))

        DailyMotivationQuote()

        Spacer(modifier = Modifier.height(24.dp))

        QuickActionsSection(navController)

        Spacer(modifier = Modifier.height(24.dp))

        ProgressTracker()
    }
}

@Composable
fun DailyMotivationQuote() {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "\"Your mind is a powerful thing. When you fill it with positive thoughts, your life will start to change.\"",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.align(Alignment.CenterHorizontally) // Center align for improved readability
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "- Buddha",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally) // Center align the author
            )
        }
    }
}

@Composable
fun QuickActionsSection(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        QuickActionButton("Meditate", R.drawable.spa_icon) {
            navController.navigate("meditation")
        }
        QuickActionButton("Journal", R.drawable.edit_note_icon) {
            navController.navigate("journal")
        }
        QuickActionButton("Breathe", R.drawable.air_icon) {
            navController.navigate("breathing") // Assuming "breathing" is a valid screen in your NavHost
        }
    }
}

@Composable
fun QuickActionButton(label: String, icon: Int, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .padding(8.dp)
            .size(width = 75.dp, height = 75.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable{ onClick() }
                .padding(top = 8.dp)
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = label,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ProgressTracker() {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)) {
        Text(
            text = "Your Progress",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        ProgressTrackerItem(
            title = "Meditation Sessions",
            progress = 0.6f, // Represents 60% completion
            goal = "3 of 5 sessions"
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProgressTrackerItem(
            title = "Daily Reflection",
            progress = 0.4f, // Represents 40% completion
            goal = "2 of 5 days"
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProgressTrackerItem(
            title = "Breathing Exercises",
            progress = 0.8f, // Represents 80% completion
            goal = "4 of 5 exercises"
        )
    }
}

@Composable
fun ProgressTrackerItem(title: String, progress: Float, goal: String) {

    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 2.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = goal,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}


@Preview(showBackground = true)
@Composable
fun MyPreview() {
    MentalFitnessTheme {
        HomeScreen(navController = rememberNavController())
    }
}
