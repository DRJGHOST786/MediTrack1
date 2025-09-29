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
import com.farmmanagementsystem.data.model.Bill
import com.farmmanagementsystem.ui.screens.farmer.BottomNavigationBar
import com.farmmanagementsystem.viewmodel.FarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillListScreen(navController: NavHostController, viewModel: FarmViewModel = viewModel()) {
    val bills by remember { mutableStateOf(viewModel.getBills()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bills") }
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
            items(bills) { bill ->
                BillCard(bill = bill)
            }
        }
    }
}

@Composable
fun BillCard(bill: Bill) {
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
            Text("Date: ${bill.date}", style = MaterialTheme.typography.bodyLarge)
            Text("Amount: $${bill.amount}", style = MaterialTheme.typography.bodyMedium)
            Text("Description: ${bill.description}", style = MaterialTheme.typography.bodyMedium)
            Text("Status: ${bill.status}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
