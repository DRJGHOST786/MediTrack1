package com.farmmanagementsystem.ui.screens.farmer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.Animal
import com.farmmanagementsystem.ui.screens.farmer.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val animals by remember { mutableStateOf(viewModel.getAnimals()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Animals") }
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
            items(animals) { animal ->
                AnimalCard(animal = animal)
            }
        }
    }
}

@Composable
fun AnimalCard(animal: Animal) {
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
            Text("Name: ${animal.name}", style = MaterialTheme.typography.bodyLarge)
            Text("Breed: ${animal.breed}", style = MaterialTheme.typography.bodyMedium)
            Text("Age: ${animal.age}", style = MaterialTheme.typography.bodyMedium)
            Text("Health: ${animal.healthStatus}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
