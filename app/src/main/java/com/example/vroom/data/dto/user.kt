package com.example.vroom.data.dto


data class RespondUser(
    val message: String,
    val data: User
)

data class User(
    val Id: String,
    val Name     :String,
    val Email    :String,
    val Username: String,
    val Phone:    String,
    val Photo:    String? = null
)