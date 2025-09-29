package com.farmmanagementsystem.ui.screens.farmmanager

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
            onClick = { navController.navigate("farm_manager_dashboard") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = "Batches") },
            label = { Text("Batches") },
            selected = false,
            onClick = { navController.navigate("farm_manager_batches") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "Reports") },
            label = { Text("Reports") },
            selected = false,
            onClick = { /* Navigate to reports */ }
        )
    }
}
