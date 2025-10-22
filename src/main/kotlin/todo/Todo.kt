package com.example.todo

import kotlinx.serialization.Serializable

enum class Priority {
    Low, Medium, High
}

@Serializable
data class Todo(
    val name: String,
    val description: String,
    val priority: Priority,
)
