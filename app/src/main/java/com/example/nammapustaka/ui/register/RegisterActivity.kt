package com.example.nammapustaka.ui.register

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.User
import com.example.nammapustaka.ui.login.LoginActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var selectedRole = "Student"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        db = AppDatabase.getDatabase(this)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<TextInputEditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)
        val btnGoLogin = findViewById<TextView>(R.id.btnGoLogin)
        val cardStudent = findViewById<MaterialCardView>(R.id.cardStudent)
        val cardTeacher = findViewById<MaterialCardView>(R.id.cardTeacher)

        findViewById<android.widget.ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        cardStudent.setOnClickListener {
            selectedRole = "Student"
            updateRoleUI(cardStudent, cardTeacher)
        }

        cardTeacher.setOnClickListener {
            selectedRole = "Teacher"
            updateRoleUI(cardTeacher, cardStudent)
        }

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirmPassword.text.toString().trim()

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                db.userDao().insertUser(
                    User(
                        username = username,
                        email = email,
                        password = password,
                        role = selectedRole.lowercase()
                    )
                )
                Toast.makeText(this@RegisterActivity, "Registered Successfully", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                finish()
            }
        }

        btnGoLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun updateRoleUI(selected: MaterialCardView, unselected: MaterialCardView) {
        selected.setCardBackgroundColor(getColor(R.color.primary_light))
        selected.strokeColor = getColor(R.color.primary)
        selected.strokeWidth = 4

        unselected.setCardBackgroundColor(getColor(R.color.white))
        unselected.strokeColor = getColor(R.color.gray_border)
        unselected.strokeWidth = 2
    }
}
