package com.farmmanagementsystem.ui.screens.veterinarian

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun TreatmentRequestListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val requests by remember { mutableStateOf(viewModel.getTreatmentRequests()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Treatment Requests") }
            )
        },
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            items(requests) { request ->
                TreatmentRequestCard(request = request)
            }
        }
    }
}

@Composable
fun TreatmentRequestCard(request: TreatmentRequest) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("animal ID: ${request.animalId}", style = MaterialTheme.typography.bodyLarge)
            Text("Request Date: ${request.requestDate}", style = MaterialTheme.typography.bodyMedium)
            Text("Status: ${request.status}", style = MaterialTheme.typography.bodyMedium)
            Text("Description: ${request.description}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
