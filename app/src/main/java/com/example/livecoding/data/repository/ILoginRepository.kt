package com.example.livecoding.data.repository

import com.example.livecoding.data.model.Password
import com.example.livecoding.data.model.Username

interface ILoginRepository {

    suspend fun login(username: Username, password: Password)
}