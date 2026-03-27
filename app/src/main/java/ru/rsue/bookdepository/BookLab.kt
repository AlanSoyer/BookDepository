package ru.rsue.bookdepository

import java.util.UUID

class BookLab {
    val books: MutableList<Book> = mutableListOf()

    init {
        for (i in 0..99) {
            val book = Book()
            book.title = "Книга #$i"
            books.add(book)
        }
    }

    fun getBook(id: UUID): Book? {
        return books.find { it.id == id }
    }

    companion object {
        private var INSTANCE: BookLab? = null

        fun get(): BookLab {
            if (INSTANCE == null) {
                INSTANCE = BookLab()
            }
            return INSTANCE!!
        }
    }
}