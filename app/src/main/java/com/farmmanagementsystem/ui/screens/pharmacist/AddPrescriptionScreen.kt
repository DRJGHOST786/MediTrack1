package com.farmmanagementsystem.ui.screens.pharmacist

import androidx.compose.foundation.layout.*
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
fun AddPrescriptionScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    var treatmentRequestId by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var medication by remember { mutableStateOf("") }
    var dosage by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create New Prescription") }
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
                value = treatmentRequestId,
                onValueChange = { treatmentRequestId = it },
                label = { Text("Treatment Request ID") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = date,
                onValueChange = { date = it },
                label = { Text("Date (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = medication,
                onValueChange = { medication = it },
                label = { Text("Medication") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = dosage,
                onValueChange = { dosage = it },
                label = { Text("Dosage") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (treatmentRequestId.isNotEmpty() && date.isNotEmpty() && medication.isNotEmpty() && dosage.isNotEmpty()) {
                        viewModel.addPrescription(Prescription("", treatmentRequestId, date, medication, dosage))
                        navController.navigate("pharmacist_prescriptions")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create Prescription")
            }
        }
    }
}
