package com.example.shoppingapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shoppingapp.presentation.utils.Banner
import com.example.shoppingapp.presentation.utils.LogOutAlertDialog
import com.example.shoppingapp.presentation.utils.ProductItem
import com.example.shoppingapp.presentation.utils.SuccessAlertDialog
import com.example.shoppingapp.presentation.viewmodel.HomeUiState
import com.example.shoppingapp.presentation.viewmodel.ShoppingViewModel

@Composable
fun HomeScreenRoute(
    onProductClick: (String) -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: ShoppingViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onProductClick = onProductClick,
        onLogOutClick = viewModel::onLogOutClick,
        onDismissLogOut = viewModel::onDismissLogOutDialog,
        onConfirmLogOut = { viewModel.onConfirmLogOut(onNavigateToLogin) },
        onSuccessGoToHome = {
            viewModel.onDismissRegistrationSuccess { /* already on Home */ }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onProductClick: (String) -> Unit,
    onLogOutClick: () -> Unit,
    onDismissLogOut: () -> Unit,
    onConfirmLogOut: () -> Unit,
    onSuccessGoToHome: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shop") },
                actions = {
                    IconButton(onClick = onLogOutClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Log out"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading && uiState.products.isEmpty() -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                uiState.errorMessage != null && uiState.products.isEmpty() -> {
                    Text(
                        text = uiState.errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        if (uiState.banners.isNotEmpty()) {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Banner(banners = uiState.banners)
                            }
                        }

                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                                Text(
                                    text = "Flash Sale",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }

                        items(
                            items = uiState.products,
                            key = { it.productId.ifBlank { it.name } }
                        ) { product ->
                            ProductItem(
                                product = product,
                                onProductClick = { onProductClick(product.productId) }
                            )
                        }
                    }
                }
            }

            if (uiState.showLogOutDialog) {
                LogOutAlertDialog(
                    onDismiss = onDismissLogOut,
                    onConfirm = onConfirmLogOut
                )
            }

            if (uiState.showRegistrationSuccessDialog) {
                SuccessAlertDialog(
                    onClick = onSuccessGoToHome
                )
            }
        }
    }
}
