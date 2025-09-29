package com.farmmanagementsystem.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farmmanagementsystem.ui.screens.farmer.AddAnimalScreen
import com.farmmanagementsystem.ui.screens.farmer.AnimalListScreen
import com.farmmanagementsystem.ui.screens.farmer.BillListScreen
import com.farmmanagementsystem.ui.screens.farmer.FarmerDashboard

@Composable
fun FarmerNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "farmer_dashboard") {
        composable("farmer_dashboard") {
            FarmerDashboard(navController = navController)
        }
        composable("farmer_animals") {
            AnimalListScreen(navController = navController)
        }
        composable("farmer_add_animal") {
            AddAnimalScreen(navController = navController)
        }
        composable("farmer_bills") {
            BillListScreen(navController = navController)
        }
    }
}
