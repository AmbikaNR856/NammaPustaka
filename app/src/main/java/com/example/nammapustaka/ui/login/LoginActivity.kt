package com.example.nammapustaka.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.ui.forgot.ForgotPasswordActivity
import com.example.nammapustaka.ui.register.RegisterActivity
import com.example.nammapustaka.ui.student.StudentDashboardActivity
import com.example.nammapustaka.ui.teacher.TeacherDashboardActivity
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private var selectedRole = "Student"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        db = AppDatabase.getDatabase(this)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvForgot = findViewById<TextView>(R.id.tvForgot)
        val btnRegister = findViewById<TextView>(R.id.btnGoRegister)
        val cardStudent = findViewById<MaterialCardView>(R.id.cardStudent)
        val cardTeacher = findViewById<MaterialCardView>(R.id.cardTeacher)

        // Initialize UI to match the default selectedRole ("Student")
        updateRoleUI(cardStudent, cardTeacher)

        // UI Logic for Role Selection
        cardStudent.setOnClickListener {
            selectedRole = "Student"
            updateRoleUI(cardStudent, cardTeacher)
        }

        cardTeacher.setOnClickListener {
            selectedRole = "Teacher"
            updateRoleUI(cardTeacher, cardStudent)
        }

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val user = db.userDao().loginUser(username, password)
                    if (user != null) {
                        // Use ignoreCase = true to handle "student" (DB) vs "Student" (UI)
                        if (user.role.equals(selectedRole, ignoreCase = true)) {
                            val destination = if (user.role.equals("Teacher", ignoreCase = true)) {
                                TeacherDashboardActivity::class.java
                            } else {
                                StudentDashboardActivity::class.java
                            }
                            val intent = Intent(this@LoginActivity, destination)
                            intent.putExtra("USERNAME", user.username)
                            startActivity(intent)
                            finish()
                        } else {
                            Toast.makeText(this@LoginActivity, "Incorrect role selected", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@LoginActivity, "Invalid Credentials", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@LoginActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        tvForgot.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }

    private fun updateRoleUI(selected: MaterialCardView, unselected: MaterialCardView) {
        selected.setCardBackgroundColor(ContextCompat.getColor(this, R.color.primary_light))
        selected.setStrokeColor(ContextCompat.getColorStateList(this, R.color.primary))
        selected.strokeWidth = 4

        unselected.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white))
        unselected.setStrokeColor(ContextCompat.getColorStateList(this, R.color.gray_border))
        unselected.strokeWidth = 2
    }
}
