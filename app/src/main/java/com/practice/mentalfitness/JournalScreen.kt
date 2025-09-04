package com.practice.mentalfitness

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun JournalScreen(navController: NavController){
    val journalEntries = remember { mutableStateListOf<JournalEntry>() }
    var currentEntry by remember{ mutableStateOf("") }
    var mood by remember{ mutableStateOf("") }
    var gratitude by remember{ mutableStateOf("") }
    val isAnalyticsVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = "Daily Journal",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Icon(
                painter = painterResource(id = R.drawable.show_chart),
                contentDescription = "View Analytics",
                tint = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        if(isAnalyticsVisible){
            MoodAnalyticsPopup(journalEntries)
        }

        Text(
            text = "How are you feeling today?",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        MoodSelector(mood = mood, onMoodSelected = { mood = it })
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "What are you grateful for?",
            style = MaterialTheme.typography.bodyLarge
        )
        OutlinedTextField(
            value = gratitude,
            onValueChange = { gratitude = it },
            label = { Text("Gratitude") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Write your thoughts",
            style = MaterialTheme.typography.bodyLarge
        )
        OutlinedTextField(
            value = currentEntry,
            onValueChange = { currentEntry = it },
            label = { Text("Start writing...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if(currentEntry.isNotEmpty()){
                    journalEntries.add(
                        JournalEntry(
                            content = currentEntry,
                            mood = mood,
                            gratitude = gratitude,
                            timestamp = System.currentTimeMillis()
                        )
                    )
                    currentEntry = ""
                    gratitude = ""
                    mood = ""
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Save")
        }
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Previous Entries",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(journalEntries) {
                entry -> JournalEntryCard(entry)
            }
        }
    }
}

@Composable
fun JournalEntryCard(entry: JournalEntry) {

}

@Composable
fun MoodSelector(mood: String, onMoodSelected: (String) -> Unit) {
    val moods = listOf(
//        "Happy" to R.raw.happy_face,
//        "Sad" to R.raw.sad_face,
        "Angry" to R.drawable.angry,
        "Relaxed" to R.drawable.relieved,
        "Tired" to R.drawable.tired
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly) {

        moods.forEach { (moodName, icon) ->
            IconButton(
                onClick = { onMoodSelected(moodName) },
                modifier = Modifier
                    .background(
                        color = if (mood == moodName) {
                            MaterialTheme.colorScheme.primary
                        }
                        else {
                            Color.LightGray
                        },
                        shape = CircleShape
                    )
                    .padding(8.dp)
            ) {
                val painter = painterResource(id = icon)
                Image(
                    painter = painter,
                    contentDescription = moodName,
                    modifier = Modifier.size(48.dp)
                )
            }
        }

    }
}

@Composable
fun MoodAnalyticsPopup(journalEntries: List<JournalEntry>) {

}

data class JournalEntry(
    val content: String,
    val mood: String = "",
    val gratitude: String? = null,
    val timestamp: Long

)

@Preview(showBackground = true)
@Composable
fun JournalScreenPreview() {
    JournalScreen(navController = rememberNavController())
}

