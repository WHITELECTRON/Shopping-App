
package com.example.shoppingapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun signUp(email: String, password: String) {
        authenticate {
            authRepository.signUp(email, password)
        }
    }

    fun signIn(email: String, password: String) {
        authenticate {
            authRepository.signIn(email, password)
        }
    }

    private fun authenticate(action: suspend () -> Unit) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                action()
                _uiState.value = AuthUiState(
                    successMessage = "Authentication successful"
                )
            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = e.message ?: "Something went wrong"
                )
            }
        }
    }
}
