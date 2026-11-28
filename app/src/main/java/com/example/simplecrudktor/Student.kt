package com.example.simplecrudktor

import kotlinx.serialization.Serializable

@Serializable
data class Student(
    val id: Int? = null,
    val name: String,
    val course: String,
    val email: String
)