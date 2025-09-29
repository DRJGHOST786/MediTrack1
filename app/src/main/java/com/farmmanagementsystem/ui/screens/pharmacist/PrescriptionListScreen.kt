package com.farmmanagementsystem.ui.screens.pharmacist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.Prescription
import com.farmmanagementsystem.ui.screens.pharmacist.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrescriptionListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val prescriptions by remember { mutableStateOf(viewModel.getPrescriptions()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prescriptions") }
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
            items(prescriptions) { prescription ->
                PrescriptionCard(prescription = prescription)
            }
        }
    }
}

@Composable
fun PrescriptionCard(prescription: Prescription) {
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
            Text("Treatment Request ID: ${prescription.treatmentRequestId}", style = MaterialTheme.typography.bodyLarge)
            Text("Date: ${prescription.date}", style = MaterialTheme.typography.bodyMedium)
            Text("Medication: ${prescription.medication}", style = MaterialTheme.typography.bodyMedium)
            Text("Dosage: ${prescription.dosage}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
