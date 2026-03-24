package com.example.livecoding.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.livecoding.ui.login.viewModel.LoginEvent
import com.example.livecoding.ui.login.viewModel.LoginViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginRoute(
    goToMainScreen: () -> Unit,
    viewModel: LoginViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.event.collectLatest {
            when (it) {
                LoginEvent.LoggedIn -> {
                    goToMainScreen()
                }
            }
        }
    }

    LoginScreen(
        username = state.userName,
        password = state.password,
        onPasswordChanged = viewModel::onPasswordChanged,
        onUserNameChanged = viewModel::onUserNameChanged,
        isLoading = state.isLoading,
        onLogin = viewModel::onLoginButtonClicked,
        errorMessage = state.errorMesage
    )
}

@Composable
private fun LoginScreen(
    username: String,
    password: String,
    onUserNameChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onLogin: () -> Unit,
    isLoading: Boolean,
    errorMessage: String?
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = username,
            onValueChange = onUserNameChanged,
            placeholder = {
                Text("Username")
            }
        )

        TextField(
            modifier = Modifier.padding(top = 8.dp),
            value = password,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            onValueChange = onPasswordChanged,
            placeholder = {
                Text("Password")
            }
        )

        Button(modifier = Modifier.padding(top = 8.dp), onClick = onLogin) {
            Text("Login")
        }

        if (isLoading) {
            CircularProgressIndicator()
        }

        if (errorMessage != null) {
            Text("Error: $errorMessage", color = Color.Red)
        }
    }
}