package com.example.libary

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.libary.api.ApiUtil
import com.example.libary.databinding.ActivityRegisterBinding
import com.example.libary.model.Student
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val studentApi = ApiUtil.studentApiService

        binding.registerButton.setOnClickListener {
            val fullName = binding.fullNameInput.text.toString()
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()

            if (fullName.isBlank() || email.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Lütfen tüm alanları doldurun", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val student = Student(0, fullName, email, password)
            Log.d("REGISTER_DEBUG", "Gönderilen Öğrenci: $student")

            studentApi.addStudent(student).enqueue(object : Callback<Student> {
                override fun onResponse(call: Call<Student>, response: Response<Student>) {
                    if (response.isSuccessful) {
                        val registeredStudent = response.body()
                        Log.d("REGISTER_DEBUG", "Başarılı kayıt: $registeredStudent")

                        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE).edit()
                        sharedPref.putInt("studentId", registeredStudent?.id ?: -1)
                        sharedPref.putString("email", registeredStudent?.email ?: "")
                        sharedPref.putString("fullName", registeredStudent?.fullName ?: "")
                        sharedPref.apply()

                        Toast.makeText(this@RegisterActivity, "Kayıt başarılı", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        val errorBody = response.errorBody()?.string()
                        Log.e("REGISTER_ERROR", "Kayıt başarısız - HTTP ${response.code()}: $errorBody")
                        Toast.makeText(
                            this@RegisterActivity,
                            "Kayıt başarısız: ${response.code()}\n$errorBody",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<Student>, t: Throwable) {
                    Log.e("REGISTER_ERROR", "Sunucuya bağlanılamadı: ${t.message}")
                    Toast.makeText(
                        this@RegisterActivity,
                        "Bağlantı hatası: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }
    }
}
