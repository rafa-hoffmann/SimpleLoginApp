package com.example.livecoding.data.repository

import com.example.livecoding.data.exceptions.InvalidPasswordException
import com.example.livecoding.data.exceptions.InvalidPasswordLength
import com.example.livecoding.data.model.Password
import com.example.livecoding.data.model.Username
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class LoginRepository : ILoginRepository {

    private val validUsers = mapOf(
        Username("test") to Password("password")
    )

    override suspend fun login(username: Username, password: Password) {
        withContext(Dispatchers.IO) {
            delay(1000)

            if (password.password.length < 5) {
                throw InvalidPasswordLength()
            }

            if (validUsers[username] != password) {
                throw InvalidPasswordException()
            }
        }
    }
}