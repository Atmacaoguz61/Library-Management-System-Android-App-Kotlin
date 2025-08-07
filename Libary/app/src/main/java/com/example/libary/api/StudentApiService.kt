package com.example.libary.api

import com.example.libary.model.Student
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.*

interface StudentApiService {

    @GET("api/Student")
    fun getAllStudents(): Call<List<Student>>

    @GET("api/Student/{id}")
    fun getStudentById(@Path("id") id: Int): Call<Student>

    @POST("api/Student")
    fun addStudent(@Body student: Student): Call<Student>

    @POST("api/Student/login")
    fun loginStudent(@Body student: Student): Call<Student>

}
