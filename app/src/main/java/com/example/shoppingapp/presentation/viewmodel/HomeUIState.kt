package com.example.shoppingapp.presentation.viewmodel

import com.example.shoppingapp.domain.models.BannerDataModels
import com.example.shoppingapp.domain.models.ProductDataModels

data class HomeUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val banners: List<BannerDataModels> = emptyList(),
    val products: List<ProductDataModels> = emptyList(),
    val showLogOutDialog: Boolean = false,
    val showRegistrationSuccessDialog: Boolean = false
)
