package com.farmmanagementsystem.ui.navigation.veterinarian

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farmmanagementsystem.ui.screens.veterinarian.AddTreatmentRequestScreen
import com.farmmanagementsystem.ui.screens.veterinarian.TreatmentRequestListScreen
import com.farmmanagementsystem.ui.screens.veterinarian.VeterinarianDashboard

@Composable
fun VeterinarianNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "veterinarian_dashboard") {
        composable("veterinarian_dashboard") {
            VeterinarianDashboard(navController = navController)
        }
        composable("veterinarian_requests") {
            TreatmentRequestListScreen(navController = navController)
        }
        composable("veterinarian_add_request") {
            AddTreatmentRequestScreen(navController = navController)
        }
    }
}
