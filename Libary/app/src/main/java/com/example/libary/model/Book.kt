package com.example.libary.model

data class Book(
    val id: Int? = null,
    val title: String,
    val author: String,
    val isbn: String,
    val libraryId: Int
)
