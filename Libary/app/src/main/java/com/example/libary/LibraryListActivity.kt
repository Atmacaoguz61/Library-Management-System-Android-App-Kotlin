package com.example.libary

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityLibraryListBinding
import com.example.libary.model.Library
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LibraryListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLibraryListBinding
    private lateinit var adapter: LibraryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLibraryListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = LibraryAdapter()
        binding.recyclerViewLibraries.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewLibraries.adapter = adapter

        getLibrariesFromApi()
    }

    private fun getLibrariesFromApi() {
        ApiUtil.libraryApiService.getAllLibraries().enqueue(object : Callback<List<Library>> {
            override fun onResponse(call: Call<List<Library>>, response: Response<List<Library>>) {
                if (response.isSuccessful) {
                    val libraryList = response.body() ?: emptyList()
                    adapter.setLibraryList(libraryList)
                    Log.d("LIBRARY_LIST", "Veri geldi: $libraryList")
                } else {
                    Toast.makeText(this@LibraryListActivity, "Veri çekilemedi", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Library>>, t: Throwable) {
                Toast.makeText(this@LibraryListActivity, "Bağlantı hatası: ${t.message}", Toast.LENGTH_SHORT).show()
                Log.e("LIBRARY_LIST", "Hata: ${t.message}")
            }
        })
    }
}
