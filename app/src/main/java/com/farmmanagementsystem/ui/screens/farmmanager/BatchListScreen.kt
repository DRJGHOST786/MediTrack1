package com.farmmanagementsystem.ui.screens.farmmanager

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.Batch
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatchListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val batches by remember { mutableStateOf(viewModel.getBatches()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Batches") }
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
            items(batches) { batch ->
                BatchCard(batch = batch)
            }
        }
    }
}

@Composable
fun BatchCard(batch: Batch) {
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
            Text("Name: ${batch.name}", style = MaterialTheme.typography.bodyLarge)
            Text("Creation Date: ${batch.creationDate}", style = MaterialTheme.typography.bodyMedium)
            Text("Animal Count: ${batch.animalCount}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
