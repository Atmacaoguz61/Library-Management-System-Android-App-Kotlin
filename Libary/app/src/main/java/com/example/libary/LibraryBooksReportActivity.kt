package com.example.libary

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.libary.adapter.BookAdapter
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityLibraryBooksReportBinding
import com.example.libary.model.Book
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LibraryBooksReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLibraryBooksReportBinding
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLibraryBooksReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = BookAdapter()
        binding.recyclerViewLibraryBooks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewLibraryBooks.adapter = adapter

        binding.buttonFetch.setOnClickListener {
            val libraryId = binding.editTextLibraryId.text.toString().toIntOrNull()
            if (libraryId != null) {
                fetchBooksByLibrary(libraryId)
            } else {
                Toast.makeText(this, "Geçerli kütüphane ID girin", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchBooksByLibrary(libraryId: Int) {
        ApiUtil.studentReportApiService.getBooksByLibraryId(libraryId)
            .enqueue(object : Callback<List<Book>> {
                override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                    if (response.isSuccessful) {
                        val books = response.body() ?: emptyList()
                        adapter.setBookList(books)
                    } else {
                        Toast.makeText(this@LibraryBooksReportActivity, "Veri alınamadı", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                    Toast.makeText(this@LibraryBooksReportActivity, "Hata: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
