package com.example.libary.model

import com.google.gson.annotations.SerializedName

data class Student(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("fullName")
    val fullName: String = "",

    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String
)
