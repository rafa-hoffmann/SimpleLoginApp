package com.example.livecoding.ui.login.viewModel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.livecoding.data.exceptions.InvalidPasswordException
import com.example.livecoding.data.exceptions.InvalidPasswordLength
import com.example.livecoding.data.model.Password
import com.example.livecoding.data.model.Username
import com.example.livecoding.domain.LoginUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _state: MutableStateFlow<LoginUiState> = MutableStateFlow(LoginUiState.DEFAULT)
    val state = _state.asStateFlow().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LoginUiState.DEFAULT
    )

    private val _event: MutableSharedFlow<LoginEvent> = MutableSharedFlow()
    val event = _event.asSharedFlow()


    fun onUserNameChanged(value: String) {
        _state.update {
            it.copy(userName = value, errorMesage = null)
        }
    }

    fun onPasswordChanged(value: String) {
        _state.update {
            it.copy(password = value, errorMesage = null)
        }
    }

    fun onLoginButtonClicked() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true)
            }
            runCatching {
                loginUseCase.invoke(
                    Username(_state.value.userName),
                    Password(_state.value.password)
                )
            }.fold(
                onSuccess = {
                    _event.emit(LoginEvent.LoggedIn)
                },
                onFailure = {
                    when (it) {
                        is InvalidPasswordLength -> {
                            _state.update { state ->
                                state.copy(errorMesage = "Invalid password length")
                            }
                        }

                        is InvalidPasswordException -> {
                            _state.update { state ->
                                state.copy(errorMesage = "Wrong username or password")
                            }
                        }

                        else -> {
                            _state.update { state ->
                                state.copy(errorMesage = "Network error")
                            }
                        }
                    }
                }
            )

            _state.update {
                it.copy(isLoading = false)
            }
        }
    }
}


data class LoginUiState(
    val userName: String,
    val password: String,
    val isLoading: Boolean,
    val errorMesage: String?
) {
    companion object {
        val DEFAULT = LoginUiState(
            userName = "",
            password = "",
            isLoading = false,
            errorMesage = null
        )
    }
}

sealed interface LoginEvent {

    data object LoggedIn : LoginEvent
}