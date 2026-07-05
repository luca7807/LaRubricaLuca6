package com.luca.larubricaluca6

data class Contact(
    val id: Int = 0,
    val name: String,
    val surname: String,
    val phone: String,
    val email: String = "",
    val address: String = "",
    val notes: String = ""
)