package com.practice.mentalfitness

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.practice.mentalfitness.ui.theme.CustomTheme

@Composable
fun AppNavigation(navController: NavHostController) {
    CustomTheme {
        NavHost(navController = navController, startDestination = "welcome") {
            composable("welcome") { WelcomeScreen(navController) }
            composable("personalization") { PersonalizationScreen(navController) }
            composable("progress_tracking") { ProgressTrackingScreen(navController) }
            composable("notifications") { NotificationsScreen(navController) }
            composable("final_screen") { FinalScreen(navController) }
            composable("home") { HomeScreen(navController) }
            composable("meditation") { MeditationScreen(navController) }
//            composable("journal") { JournalScreen(navController) }
//        composable("profile") { ProfileScreen(navController) }
        }
    }
}