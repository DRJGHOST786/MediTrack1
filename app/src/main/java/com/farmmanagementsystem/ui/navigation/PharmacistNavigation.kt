package com.farmmanagementsystem.ui.navigation.pharmacist

import PharmacistDashboard
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun PharmacistNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "pharmacist_dashboard") {
        composable("pharmacist_dashboard") {
            PharmacistDashboard(navController = navController)
        }
        composable("pharmacist_prescriptions") {
            PrescriptionListScreen(navController = navController)
        }
        composable("pharmacist_add_prescription") {
            AddPrescriptionScreen(navController = navController)
        }
    }
}

@Composable
fun AddPrescriptionScreen(navController: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun PrescriptionListScreen(navController: NavHostController) {
    TODO("Not yet implemented")
}
