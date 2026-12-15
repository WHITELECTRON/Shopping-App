package com.example.shoppingapp.common

data class HomeScreenState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val category: List<CategoryDataModels>? = null,
    val products: List<ProductDataModels>? = null,
    val banner: List<BannerDataModels>? = null
)