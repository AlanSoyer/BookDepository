package ru.rsue.bookdepository.api

data class BookResponse(
    val id: Int,
    val title: String,
    val body: String? = null
)
