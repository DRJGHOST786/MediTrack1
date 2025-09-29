package com.farmmanagementsystem.ui.navigation.dairymanagement

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farmmanagementsystem.ui.screens.dairymanagement.AddProductScreen
import com.farmmanagementsystem.ui.screens.dairymanagement.DairyManagementDashboard
import com.farmmanagementsystem.ui.screens.dairymanagement.ProductListScreen

@Composable
fun DairyManagementNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "dairy_management_dashboard") {
        composable("dairy_management_dashboard") {
            DairyManagementDashboard(navController = navController)
        }
        composable("dairy_management_products") {
            ProductListScreen(navController = navController)
        }
        composable("dairy_management_add_product") {
            AddProductScreen(navController = navController)
        }
    }
}
