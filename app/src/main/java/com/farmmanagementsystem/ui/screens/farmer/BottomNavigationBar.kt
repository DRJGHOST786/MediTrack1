package com.farmmanagementsystem.ui.screens.farmer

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
            onClick = { navController.navigate("farmer_dashboard") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = "Animals") },
            label = { Text("Animals") },
            selected = false,
            onClick = { navController.navigate("farmer_animals") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "Bills") },
            label = { Text("Bills") },
            selected = false,
            onClick = { navController.navigate("farmer_bills") }
        )
    }
}
