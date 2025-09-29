package com.farmmanagementsystem.ui.screens.dairymanagement

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.farmmanagementsystem.data.model.Product
import com.farmmanagementsystem.ui.screens.dairymanagement.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val products by remember { mutableStateOf(viewModel.getProducts()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Products") }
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
            items(products) { product ->
                ProductCard(product = product)
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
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
            Text("Name: ${product.name}", style = MaterialTheme.typography.bodyLarge)
            Text("Category: ${product.category}", style = MaterialTheme.typography.bodyMedium)
            Text("Price: $${product.price}", style = MaterialTheme.typography.bodyMedium)
            Text("Stock: ${product.stock}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
