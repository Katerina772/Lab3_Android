package com.example.lab3.data


data class Contact(
    val id: Int,
    val name: String,
    val phone: String,
    val email: String = ""
)