package com.farmmanagementsystem.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farmmanagementsystem.ui.screens.farmmanager.AddBatchScreen
import com.farmmanagementsystem.ui.screens.farmmanager.BatchListScreen
import com.farmmanagementsystem.ui.screens.farmmanager.FarmManagerDashboard

@Composable
fun FarmManagerNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "farm_manager_dashboard") {
        composable("farm_manager_dashboard") {
            FarmManagerDashboard(navController = navController)
        }
        composable("farm_manager_batches") {
            BatchListScreen(navController = navController)
        }
        composable("farm_manager_add_batch") {
            AddBatchScreen(navController = navController)
        }
    }
}
