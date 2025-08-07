package com.example.libary

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityProfileBinding
import com.example.libary.model.StudentBookReport
import com.example.libary.adapter.StudentBookReportAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private lateinit var adapter: StudentBookReportAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        val studentId = sharedPref.getInt("studentId", -1)
        val email = sharedPref.getString("email", "Bilinmiyor")
        val fullName = sharedPref.getString("fullName", "Bilinmiyor")

        binding.textEmail.text = "Email: $email"
        binding.textFullName.text = "Ad Soyad: $fullName"

        adapter = StudentBookReportAdapter(emptyList())
        /*binding.recyclerViewProfileBooks.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewProfileBooks.adapter = adapter*/

        if (studentId != -1) {
            fetchBooks(studentId)
        }

        binding.buttonBack.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun fetchBooks(studentId: Int) {
        ApiUtil.studentReportApiService.getBooksByStudentId(studentId)
            .enqueue(object : Callback<List<StudentBookReport>> {
                override fun onResponse(
                    call: Call<List<StudentBookReport>>,
                    response: Response<List<StudentBookReport>>
                ) {
                    if (response.isSuccessful) {
                        val books = response.body() ?: emptyList()
                        adapter = StudentBookReportAdapter(books)
                      //  binding.recyclerViewProfileBooks.adapter = adapter
                    } else {
                        Toast.makeText(this@ProfileActivity, "Kitaplar alınamadı", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<StudentBookReport>>, t: Throwable) {
                    Toast.makeText(this@ProfileActivity, "Hata: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
