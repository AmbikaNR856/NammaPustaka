package com.example.nammapustaka.ui.profile

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PersonalDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_details)

        val username = intent.getStringExtra("USERNAME") ?: ""
        val role = intent.getStringExtra("ROLE") ?: "student"
        val db = AppDatabase.getDatabase(this)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etClass = findViewById<TextInputEditText>(R.id.etClass)
        val etSubject = findViewById<TextInputEditText>(R.id.etSubject)
        val etPhone = findViewById<TextInputEditText>(R.id.etPhone)
        
        val tilClass = findViewById<TextInputLayout>(R.id.tilClass)
        val tilSubject = findViewById<TextInputLayout>(R.id.tilSubject)
        val tilPhone = findViewById<TextInputLayout>(R.id.tilPhone)
        
        val btnSave = findViewById<MaterialButton>(R.id.btnSave)

        etUsername.setText(username)

        // Setup visibility based on role
        if (role.equals("teacher", ignoreCase = true)) {
            tilClass.visibility = View.GONE
            tilSubject.visibility = View.VISIBLE
            tilPhone.visibility = View.VISIBLE
        } else {
            tilClass.visibility = View.VISIBLE
            tilSubject.visibility = View.GONE
            tilPhone.visibility = View.GONE
        }

        // Load existing data
        lifecycleScope.launch {
            val user = withContext(Dispatchers.IO) {
                db.userDao().getUserByUsername(username)
            }
            user?.let {
                etEmail.setText(it.email)
                if (it.role.equals("teacher", ignoreCase = true)) {
                    etSubject.setText(it.subject)
                    etPhone.setText(it.phone)
                } else {
                    etClass.setText(it.className)
                }
            }
        }

        // Save Logic
        btnSave.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val className = etClass.text.toString().trim()
            val subject = etSubject.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val user = withContext(Dispatchers.IO) {
                    db.userDao().getUserByUsername(username)
                }
                user?.let {
                    val updatedUser = if (it.role.equals("teacher", ignoreCase = true)) {
                        it.copy(email = email, subject = subject, phone = phone)
                    } else {
                        it.copy(email = email, className = className)
                    }
                    
                    withContext(Dispatchers.IO) {
                        db.userDao().updateUser(updatedUser)
                    }
                    Toast.makeText(this@PersonalDetailsActivity, "Details saved successfully", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}
