package com.example.nammapustaka.ui.forgot

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ForgotPasswordActivity : AppCompatActivity() {

    private val generatedCode = "1234" // Hardcoded for simulation

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etNewPassword = findViewById<TextInputEditText>(R.id.etNewPassword)
        val etConfirmPassword = findViewById<TextInputEditText>(R.id.etConfirmPassword)
        val etCode = findViewById<TextInputEditText>(R.id.etCode)

        val btnSendCode = findViewById<MaterialButton>(R.id.btnSendCode)
        val btnResetPassword = findViewById<MaterialButton>(R.id.btnResetPassword)

        val layoutVerification = findViewById<LinearLayout>(R.id.layoutVerification)

        findViewById<android.widget.ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        btnSendCode.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val newPass = etNewPassword.text.toString().trim()
            val confirmPass = etConfirmPassword.text.toString().trim()

            if (username.isEmpty() || email.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPass != confirmPass) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val db = AppDatabase.getDatabase(this@ForgotPasswordActivity)
                val user = withContext(Dispatchers.IO) {
                    db.userDao().getUserByUsername(username)
                }

                if (user != null && user.email == email) {
                    // Logic to "send" code to email
                    Toast.makeText(this@ForgotPasswordActivity, "Verification code (1234) sent to $email", Toast.LENGTH_LONG).show()
                    
                    // Show verification section
                    layoutVerification.visibility = View.VISIBLE
                    btnSendCode.visibility = View.GONE
                    
                    // Disable inputs to prevent tampering during verification
                    etUsername.isEnabled = false
                    etEmail.isEnabled = false
                    etNewPassword.isEnabled = false
                    etConfirmPassword.isEnabled = false
                } else {
                    Toast.makeText(this@ForgotPasswordActivity, "User not found or email mismatch", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnResetPassword.setOnClickListener {
            val code = etCode.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val newPass = etNewPassword.text.toString().trim()

            if (code == generatedCode) {
                lifecycleScope.launch {
                    val db = AppDatabase.getDatabase(this@ForgotPasswordActivity)
                    val user = withContext(Dispatchers.IO) {
                        db.userDao().getUserByUsername(username)
                    }
                    
                    if (user != null) {
                        val updatedUser = user.copy(password = newPass)
                        withContext(Dispatchers.IO) {
                            db.userDao().updateUser(updatedUser)
                        }
                        Toast.makeText(this@ForgotPasswordActivity, "Password changed successfully!", Toast.LENGTH_LONG).show()
                        finish()
                    }
                }
            } else {
                Toast.makeText(this, "Invalid verification code. Use 1234", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
