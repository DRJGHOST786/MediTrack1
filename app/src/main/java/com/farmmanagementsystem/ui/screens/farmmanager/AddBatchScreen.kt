package com.farmmanagementsystem.ui.screens.farmmanager

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.Batch
import com.farmmanagementsystem.ui.screens.farmmanager.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBatchScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    var name by remember { mutableStateOf("") }
    var creationDate by remember { mutableStateOf("") }
    var animalCount by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create New Batch") }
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
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = creationDate,
                onValueChange = { creationDate = it },
                label = { Text("Creation Date (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = animalCount,
                onValueChange = { animalCount = it },
                label = { Text("Animal Count") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (name.isNotEmpty() && creationDate.isNotEmpty() && animalCount.isNotEmpty()) {
                        viewModel.addBatch(Batch("", name, creationDate, animalCount.toInt()))
                        navController.navigate("farm_manager_batches")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create Batch")
            }
        }
    }
}
