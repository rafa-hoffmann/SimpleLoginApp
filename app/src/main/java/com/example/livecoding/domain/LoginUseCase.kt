package com.example.livecoding.domain

import com.example.livecoding.data.model.Password
import com.example.livecoding.data.model.Username
import com.example.livecoding.data.repository.ILoginRepository

class LoginUseCase(private val loginRepository: ILoginRepository) {

    suspend operator fun invoke(username: Username, password: Password) {
        loginRepository.login(username, password)
    }
}