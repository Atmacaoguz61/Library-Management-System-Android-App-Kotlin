package com.example.libary.api

object ApiUtil {

    private const val BASE_URL = "http://192.168.1.38:5282/"


    val studentApiService: StudentApiService
        get() = RetrofitClient.getClient(BASE_URL).create(StudentApiService::class.java)

    val libraryApiService: LibraryApiService
        get() = RetrofitClient.getClient(BASE_URL).create(LibraryApiService::class.java)

    val bookApiService: BookApiService
        get() = RetrofitClient.getClient(BASE_URL).create(BookApiService::class.java)

    val studentReportApiService: StudentReportApiService
        get() = RetrofitClient.getClient(BASE_URL).create(StudentReportApiService::class.java)


    // ✅ Eksik olan satır
    val studentBookApiService: StudentBookApiService
        get() = RetrofitClient.getClient(BASE_URL).create(StudentBookApiService::class.java)
}
