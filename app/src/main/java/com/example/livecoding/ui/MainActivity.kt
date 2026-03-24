package com.example.livecoding.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.livecoding.ui.login.LoginRoute
import com.example.livecoding.ui.main.MainRoute
import com.example.livecoding.ui.theme.LiveCodingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiveCodingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        var isLoggedIn by remember { mutableStateOf(false) }

                        if (!isLoggedIn) {
                            LoginRoute(
                                goToMainScreen = {
                                    isLoggedIn = true
                                }
                            )
                        } else {
                            MainRoute()
                        }
                    }
                }
            }
        }
    }
}