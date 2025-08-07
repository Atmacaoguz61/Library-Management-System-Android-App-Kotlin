package com.example.libary.api

import com.example.libary.model.Book
import retrofit2.Call
import retrofit2.http.GET

interface BookApiService {

    @GET("api/book")
    fun getAllBooks(): Call<List<Book>>

}
