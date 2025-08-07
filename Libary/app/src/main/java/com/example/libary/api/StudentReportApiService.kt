package com.example.libary.api

import com.example.libary.model.Book
import com.example.libary.model.StudentBookReport
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface StudentReportApiService {
    @GET("api/Report/student/{studentId}")
    fun getBooksByStudentId(@Path("studentId") studentId: Int): Call<List<StudentBookReport>>


    @GET("api/report/library/{libraryId}")
    fun getBooksByLibraryId(@Path("libraryId") libraryId: Int): Call<List<Book>>

}
