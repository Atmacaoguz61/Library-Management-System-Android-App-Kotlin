package com.example.libary.model

import com.google.gson.annotations.SerializedName

data class Library(
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("location")
    val location: String
)
