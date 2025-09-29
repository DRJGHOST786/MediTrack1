package com.farmmanagementsystem.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoleSelectionScreen(navController: NavController) {
    var selectedRole by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Farm Management System") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text("Select Your Role", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(16.dp))

                RoleCard("Farmer") { selectedRole = "Farmer" }
                RoleCard("Farm Manager") { selectedRole = "Farm Manager" }
                RoleCard("Veterinarian") { selectedRole = "Veterinarian" }
                RoleCard("Pharmacist") { selectedRole = "Pharmacist" }
                RoleCard("Dairy Management") { selectedRole = "Dairy Management" }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (selectedRole != null) {
                            val navigationRoute = when (selectedRole) {
                                "Farmer" -> "farmer_navigation"
                                "Farm Manager" -> "farm_manager_navigation"
                                "Veterinarian" -> "veterinarian_navigation"
                                "Pharmacist" -> "pharmacist_navigation"
                                "Dairy Management" -> "dairy_management_navigation"
                                else -> ""
                            }
                            navController.navigate(navigationRoute)
                        }
                    },
                    enabled = selectedRole != null
                ) {
                    Text("Login")
                }
            }
        }
    }
}

@Composable
fun RoleCard(roleName: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(roleName, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
