package com.example.livecoding.data.model

@JvmInline
value class Password(val password: String) {
    override fun toString(): String {
        return "*******"
    }
}