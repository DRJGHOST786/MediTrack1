package com.farmmanagementsystem.ui.screens.pharmacist

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = true,
            onClick = { navController.navigate("pharmacist_dashboard") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = "Prescriptions") },
            label = { Text("Prescriptions") },
            selected = false,
            onClick = { navController.navigate("pharmacist_prescriptions") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "Inventory") },
            label = { Text("Inventory") },
            selected = false,
            onClick = { /* Navigate to inventory */ }
        )
    }
}
