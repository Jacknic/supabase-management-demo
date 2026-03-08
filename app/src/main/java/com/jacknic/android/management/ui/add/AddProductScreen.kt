package com.jacknic.android.management.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.compose.ui.res.stringResource
import com.jacknic.android.management.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: AddProductViewModel = hiltViewModel(),
) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(R.string.add_product_text_screen_title),
                    )
                },
            )
        }
    ) { padding ->
        val showSuccess by viewModel.showSuccessMessage.collectAsState(initial = false)
        val isLoading by viewModel.isLoading.collectAsState(initial = false)

        if (isLoading) {
            LoadingScreen(
                message = "Adding Product",
                modifier = modifier.padding(padding),
                onCancelSelected = {
                    navController.navigateUp()
                }
            )
        } else if (showSuccess) {
            SuccessScreen(
                message = "Product added",
                modifier = modifier.padding(padding),
                onMoreAction = {
                    viewModel.onAddMoreProductSelected()
                },
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        } else {
            ProductForm(
                modifier = modifier.padding(padding).fillMaxSize(),
                onCreateProduct = { name, price ->
                    viewModel.onCreateProduct(name, price)
                }
            )
        }
    }
}

@Composable
fun LoadingScreen(
    message: String,
    modifier: Modifier = Modifier,
    onCancelSelected: () -> Unit = {}
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(text = message)
    }
}

@Composable
fun SuccessScreen(
    message: String,
    modifier: Modifier = Modifier,
    onMoreAction: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = message)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onMoreAction
            ) {
                Text("Add Another Product")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onNavigateBack
            ) {
                Text("Back")
            }
        }
    }
}

@Composable
fun ProductForm(
    modifier: Modifier = Modifier,
    onCreateProduct: (String, Double) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = price,
            onValueChange = { if (it.toDoubleOrNull() != null || it.isEmpty()) price = it },
            label = { Text("Price") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val priceValue = price.toDoubleOrNull() ?: 0.0
                if (name.isNotBlank() && priceValue > 0) {
                    onCreateProduct(name, priceValue)
                }
            },
            enabled = name.isNotBlank() && price.toDoubleOrNull() != null && price.toDoubleOrNull()!! > 0
        ) {
            Text("Add Product")
        }
    }
}