package com.example.shoppingapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class SubNavigation {
    @Serializable
    object LoginSignUpScreen : SubNavigation()

    @Serializable
    object HomeScreen : SubNavigation()
}

sealed class Routes {
    @Serializable
    object LoginScreen : Routes()

    @Serializable
    object SignUpScreen : Routes()

    @Serializable
    object HomeScreen : Routes()

    @Serializable
    object ProfileScreen : Routes()

    @Serializable
    object WishListScreen : Routes()

    @Serializable
    object CartScreen : Routes()

    @Serializable
    data class CheckOutScreen(val productId: String) : Routes()

    @Serializable
    object ShowAllProductsScreen : Routes()

    @Serializable
    data class ProductDetailsScreen(val productId: String) : Routes()

    @Serializable
    object AllCategoryScreen : Routes()

    @Serializable
    data class EachCategoryItemsScreen(val categoryName: String) : Routes()
}
