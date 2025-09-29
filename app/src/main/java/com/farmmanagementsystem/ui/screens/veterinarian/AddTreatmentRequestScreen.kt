package com.farmmanagementsystem.ui.screens.veterinarian

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.TreatmentRequest
import com.farmmanagementsystem.ui.screens.veterinarian.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTreatmentRequestScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    var animalId by remember { mutableStateOf("") }
    var requestDate by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Treatment Request") }
            )
        },
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = animalId,
                onValueChange = { animalId = it },
                label = { Text("animal ID") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = requestDate,
                onValueChange = { requestDate = it },
                label = { Text("Request Date (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (animalId.isNotEmpty() && requestDate.isNotEmpty() && description.isNotEmpty()) {
                        viewModel.addTreatmentRequest(TreatmentRequest("", animalId, requestDate, "Pending", description))
                        navController.navigate("veterinarian_requests")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit Request")
            }
        }
    }
}
