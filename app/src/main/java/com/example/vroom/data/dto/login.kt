package com.example.vroom.data.dto

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginRespond(
    val token: String,
    val Message: String
)

data class GoogleLoginRequest (
    val id_token: String
)