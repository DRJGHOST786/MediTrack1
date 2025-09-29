package com.farmmanagementsystem.ui.screens.veterinarian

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
            onClick = { navController.navigate("veterinarian_dashboard") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = "Treatment Requests") },
            label = { Text("Requests") },
            selected = false,
            onClick = { navController.navigate("veterinarian_requests") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "Prescriptions") },
            label = { Text("Prescriptions") },
            selected = false,
            onClick = { /* Navigate to prescriptions */ }
        )
    }
}
