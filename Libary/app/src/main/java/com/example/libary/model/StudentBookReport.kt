package com.example.libary.model

import com.google.gson.annotations.SerializedName

data class StudentBookReport(
    @SerializedName("title")
    val bookTitle: String,

    @SerializedName("author")
    val bookAuthor: String
)
