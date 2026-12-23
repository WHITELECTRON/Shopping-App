package com.example.shoppingapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.BannerDataModels
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.useCase.GetBannerUseCase
import com.example.shoppingapp.domain.useCase.GetProductInLimitUseCase
import io.github.jan.supabase.auth.Auth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val banners: List<BannerDataModels> = emptyList(),
    val products: List<ProductDataModels> = emptyList(),
    val showLogOutDialog: Boolean = false,
    val showRegistrationSuccessDialog: Boolean = false
)

@HiltViewModel
class ShoppingViewModel @Inject constructor(
    private val getBannerUseCase: GetBannerUseCase,
    private val getProductsInLimitUseCase: GetProductInLimitUseCase,
    private val auth: Auth
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeHomeData()
    }

    private fun observeHomeData() {
        viewModelScope.launch {
            combine(
                getBannerUseCase.getBanner(),
                getProductsInLimitUseCase.getProductsInLimit()
            ) { bannerState, productState ->
                bannerState to productState
            }.collect { (bannerState, productState) ->
                val isLoading = bannerState is ResultState.Loading || productState is ResultState.Loading
                val errorMessage = when {
                    bannerState is ResultState.Error -> bannerState.message
                    productState is ResultState.Error -> productState.message
                    else -> null
                }

                _uiState.update { current ->
                    current.copy(
                        isLoading = isLoading,
                        errorMessage = errorMessage,
                        banners = (bannerState as? ResultState.Success)?.data ?: current.banners,
                        products = (productState as? ResultState.Success)?.data ?: current.products
                    )
                }
            }
        }
    }

    fun onLogOutClick() {
        _uiState.update { it.copy(showLogOutDialog = true) }
    }

    fun onDismissLogOutDialog() {
        _uiState.update { it.copy(showLogOutDialog = false) }
    }

    fun onConfirmLogOut(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            try {
                auth.signOut()
            } catch (_: Exception) {}
            _uiState.update { it.copy(showLogOutDialog = false) }
            onLoggedOut()
        }
    }

    fun showRegistrationSuccess() {
        _uiState.update { it.copy(showRegistrationSuccessDialog = true) }
    }

    fun onDismissRegistrationSuccess(onGoToHome: () -> Unit) {
        _uiState.update { it.copy(showRegistrationSuccessDialog = false) }
        onGoToHome()
    }
}
