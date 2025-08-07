package com.example.libary.api

import com.example.libary.model.Library
import retrofit2.Call
import retrofit2.http.GET

interface LibraryApiService {

    @GET("api/library")
    fun getAllLibraries(): Call<List<Library>>
}
