package com.example.libary.api

import com.example.libary.model.StudentBook
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface StudentBookApiService {
    @POST("api/StudentBook")
    fun borrowBook(@Body studentBook: StudentBook): Call<Void>
}
