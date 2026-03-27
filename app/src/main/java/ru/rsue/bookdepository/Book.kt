package ru.rsue.bookdepository

import java.util.UUID

class Book {
    val id: UUID = UUID.randomUUID()
    var title: String = ""
}