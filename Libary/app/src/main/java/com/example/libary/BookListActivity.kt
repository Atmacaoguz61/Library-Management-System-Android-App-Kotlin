package com.example.libary

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.libary.adapter.BookAdapter
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityBookListBinding
import com.example.libary.model.Book
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BookListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookListBinding
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = BookAdapter()
        binding.recyclerViewBooks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewBooks.adapter = adapter

        getBooksFromApi()
    }

    private fun getBooksFromApi() {
        ApiUtil.bookApiService.getAllBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                if (response.isSuccessful) {
                    val bookList = response.body() ?: emptyList()

                   // Log: Başarılı cevap
                    Log.d("BOOK_LIST_DEBUG", "Gelen kitaplar: $bookList")
                    adapter.setBookList(bookList)

                    if (bookList.isEmpty()) {
                        Toast.makeText(this@BookListActivity, "Hiç kitap bulunamadı", Toast.LENGTH_SHORT).show()
                    }

                } else {
                    //  Log: Response başarısız
                    Log.e("BOOK_LIST_DEBUG", "Hatalı response: ${response.code()}")
                    Log.e("BOOK_LIST_DEBUG", "Hata gövdesi: ${response.errorBody()?.string() ?: "null"}")

                    Toast.makeText(this@BookListActivity, "Veri alınamadı - Kod: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                //  Log: API bağlantı hatası
                Log.e("BOOK_LIST_DEBUG", "Bağlantı hatası: ${t.message}")
                Toast.makeText(this@BookListActivity, "Bağlantı hatası: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
