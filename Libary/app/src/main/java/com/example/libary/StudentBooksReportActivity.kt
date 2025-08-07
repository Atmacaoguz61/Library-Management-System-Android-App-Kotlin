package com.example.libary

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityStudentBooksReportBinding
import com.example.libary.model.StudentBookReport
import com.example.libary.adapter.StudentBookReportAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class StudentBooksReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentBooksReportBinding
    private lateinit var adapter: StudentBookReportAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentBooksReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Kullanıcının studentId'sini SharedPreferences'tan al
        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        val studentId = sharedPref.getInt("studentId", -1)

        if (studentId == -1) {
            Toast.makeText(this, "Oturum bilgisi bulunamadı", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // RecyclerView ayarları
        binding.recyclerViewStudentBooks.layoutManager = LinearLayoutManager(this)

        // Kitapları çek
        fetchStudentBooks(studentId)
    }

    private fun fetchStudentBooks(studentId: Int) {
        ApiUtil.studentReportApiService.getBooksByStudentId(studentId)
            .enqueue(object : Callback<List<StudentBookReport>> {
                override fun onResponse(
                    call: Call<List<StudentBookReport>>,
                    response: Response<List<StudentBookReport>>
                ) {
                    if (response.isSuccessful) {
                        val bookList = response.body() ?: emptyList()
                        adapter = StudentBookReportAdapter(bookList)
                        binding.recyclerViewStudentBooks.adapter = adapter
                    } else {
                        Toast.makeText(this@StudentBooksReportActivity, "Veri alınamadı", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<StudentBookReport>>, t: Throwable) {
                    Toast.makeText(this@StudentBooksReportActivity, "Hata: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
