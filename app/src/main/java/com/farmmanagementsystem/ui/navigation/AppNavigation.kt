package com.farmmanagementsystem.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farmmanagementsystem.ui.navigation.dairymanagement.DairyManagementNavigation
import com.farmmanagementsystem.ui.navigation.pharmacist.PharmacistNavigation
import com.farmmanagementsystem.ui.navigation.veterinarian.VeterinarianNavigation
import com.farmmanagementsystem.ui.screens.RoleSelectionScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "role_selection") {
        composable("role_selection") {
            RoleSelectionScreen(navController = navController)
        }
        composable("farmer_navigation") {
            FarmerNavigation()
        }
        composable("farm_manager_navigation") {
            FarmManagerNavigation()
        }
        composable("veterinarian_navigation") {
            VeterinarianNavigation()
        }
        composable("pharmacist_navigation") {
            PharmacistNavigation()
        }
        composable("dairy_management_navigation") {
            DairyManagementNavigation()
        }
    }
}
