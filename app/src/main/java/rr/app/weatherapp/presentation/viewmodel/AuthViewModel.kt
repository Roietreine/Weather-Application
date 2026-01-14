package rr.app.weatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.domain.repository.AuthRepository
import javax.inject.Inject


@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginRepository: AuthRepository
): ViewModel(){

    private val _authState = MutableStateFlow<UiState<String>>(UiState.Idle)
    val authState: StateFlow<UiState<String>> = _authState

    fun signUp(username: String, password: String) {
        _authState.value = UiState.Loading
        if (loginRepository.signUp(username, password)) {
            _authState.value = UiState.Success("Sign-up successful")
        } else {
            _authState.value = UiState.Error("Sign-up failed")
        }
    }

    fun login(username: String, password: String) {
        _authState.value = UiState.Loading
        if (loginRepository.login(username, password)) {
            _authState.value = UiState.Success("Login successful")
        } else {
            _authState.value = UiState.Error("Invalid credentials")
        }
    }

    fun logout() {
        loginRepository.logout()
        _authState.value = UiState.Success("Logged out")
    }

    fun isLoggedIn(): Boolean = loginRepository.isLoggedIn()
}