package com.example.libary

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.libary.api.ApiUtil
import com.example.libary.model.StudentBook
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class StudentBookActivity : AppCompatActivity() {

    private lateinit var editTextStudentId: EditText
    private lateinit var editTextBookId: EditText
    private lateinit var buttonBorrow: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_book)

        editTextStudentId = findViewById(R.id.editTextStudentId)
        editTextBookId = findViewById(R.id.editTextBookId)
        buttonBorrow = findViewById(R.id.buttonBorrow)

        buttonBorrow.setOnClickListener {
            val studentId = editTextStudentId.text.toString().toIntOrNull()
            val bookId = editTextBookId.text.toString().toIntOrNull()

            if (studentId == null || bookId == null) {
                Toast.makeText(this, "Lütfen geçerli ID'ler girin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val studentBook = StudentBook(studentId = studentId, bookId = bookId)

            ApiUtil.studentBookApiService.borrowBook(studentBook).enqueue(object : Callback<Void> {
                override fun onResponse(call: Call<Void>, response: Response<Void>) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@StudentBookActivity, "Kitap başarıyla alındı", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@StudentBookActivity, "İşlem başarısız: ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<Void>, t: Throwable) {
                    Toast.makeText(this@StudentBookActivity, "Hata: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}
