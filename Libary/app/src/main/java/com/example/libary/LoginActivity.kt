package com.example.libary

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityLoginBinding
import com.example.libary.model.Student
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val TAG = "LoginDebug"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        val savedStudentId = sharedPref.getInt("studentId", -1)
        Log.d(TAG, "Kayıtlı studentId = $savedStudentId")

        if (savedStudentId != -1) {
            Log.d(TAG, "Zaten oturum açık, MainActivity'e geçiliyor.")
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString().trim()
            val password = binding.passwordInput.text.toString().trim()

            if (email.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Lütfen e-posta ve şifre girin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val student = Student(
                id = null,
                fullName = "",
                email = email,
                password = password
            )

            ApiUtil.studentApiService.loginStudent(student)
                .enqueue(object : Callback<Student> {
                    override fun onResponse(call: Call<Student>, response: Response<Student>) {
                        Log.d(TAG, "onResponse: response = $response")

                        if (response.isSuccessful) {
                            val loggedInStudent = response.body()
                            Log.d(TAG, "Gelen öğrenci: $loggedInStudent")

                            if (loggedInStudent != null) {
                                saveUserSession(
                                    studentId = loggedInStudent.id ?: -1,
                                    email = loggedInStudent.email,
                                    fullName = loggedInStudent.fullName
                                )
                                Toast.makeText(this@LoginActivity, "Giriş başarılı!", Toast.LENGTH_SHORT).show()
                                startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                                finish()
                            } else {
                                Toast.makeText(this@LoginActivity, "Boş cevap alındı", Toast.LENGTH_LONG).show()
                            }
                        } else {
                            val errorMessage = response.errorBody()?.string() ?: "Bilinmeyen hata"
                            Log.e(TAG, "HATA: $errorMessage")
                            Toast.makeText(this@LoginActivity, "Giriş başarısız: $errorMessage", Toast.LENGTH_LONG).show()
                        }
                    }

                    override fun onFailure(call: Call<Student>, t: Throwable) {
                        Log.e(TAG, "onFailure: ${t.message}")
                        Toast.makeText(this@LoginActivity, "Sunucu hatası: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        }

        binding.goToRegisterButton.setOnClickListener {
            startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
        }
    }

    private fun saveUserSession(studentId: Int, email: String, fullName: String) {
        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        with(sharedPref.edit()) {
            putInt("studentId", studentId)
            putString("email", email)
            putString("fullName", fullName)
            Log.d(TAG, "SharedPreferences Kayıt -> ID: $studentId, Email: $email, FullName: $fullName")
            commit() //  commit() ile senkron kayıt
        }
    }
}
