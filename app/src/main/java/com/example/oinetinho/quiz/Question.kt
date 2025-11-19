package com.example.oinetinho.quiz

data class Question(
    val id: Int = 0,
    val text: String = "",
    val options: List<Option> = emptyList()
)
