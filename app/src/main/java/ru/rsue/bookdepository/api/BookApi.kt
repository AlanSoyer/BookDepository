package ru.rsue.bookdepository.api

import retrofit2.http.GET

interface BookApi {
    @GET("posts")
    suspend fun getBooks(): List<BookResponse>
}
