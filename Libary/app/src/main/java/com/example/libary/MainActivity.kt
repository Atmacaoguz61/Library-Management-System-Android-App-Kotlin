package com.example.libary

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.libary.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val TAG = "MainDebug"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        val studentId = sharedPref.getInt("studentId", -1)
        val email = sharedPref.getString("email", null)
        val fullName = sharedPref.getString("fullName", null)

        Log.d(TAG, "Oturum -> ID: $studentId, Email: $email, FullName: $fullName")

        if (studentId == -1 || email.isNullOrEmpty()) {
            Log.d(TAG, "Oturum yok. LoginActivity'e dönülüyor.")
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Buton dinleyicileri
        binding.buttonLibraries.setOnClickListener {
            startActivity(Intent(this, LibraryListActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        binding.buttonBooks.setOnClickListener {
            startActivity(Intent(this, BookListActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        binding.buttonBorrowBook.setOnClickListener {
            startActivity(Intent(this, StudentBookActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        binding.buttonStudentBooks.setOnClickListener {
            startActivity(Intent(this, StudentBooksReportActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        binding.buttonLibraryBooks.setOnClickListener {
            startActivity(Intent(this, LibraryBooksReportActivity::class.java))
        }

        binding.buttonProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        binding.buttonLogout.setOnClickListener {
            sharedPref.edit().clear().apply()
            Toast.makeText(this, "Çıkış yapıldı", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    override fun onBackPressed() {
        moveTaskToBack(true)
    }
}
