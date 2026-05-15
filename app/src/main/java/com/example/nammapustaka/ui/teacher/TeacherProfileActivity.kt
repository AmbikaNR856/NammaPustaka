package com.example.nammapustaka.ui.teacher

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammapustaka.R
import com.example.nammapustaka.ui.login.LoginActivity
import com.example.nammapustaka.ui.profile.ChangePasswordActivity
import com.example.nammapustaka.ui.profile.PersonalDetailsActivity
import com.example.nammapustaka.ui.profile.SettingsActivity

class TeacherProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_profile_new)

        val username = intent.getStringExtra("USERNAME") ?: "Teacher"
        val tvProfileName = findViewById<TextView>(R.id.tvProfileName)
        
        tvProfileName.text = username

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        setupMenuItems(username)

        findViewById<LinearLayout>(R.id.btnLogout).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun setupMenuItems(username: String) {
        // Personal Details
        val personal = findViewById<View>(R.id.menuPersonalDetails)
        personal.findViewById<TextView>(R.id.tvMenuTitle).text = getString(R.string.personal_details)
        personal.findViewById<android.widget.ImageView>(R.id.ivMenuIcon).setImageResource(R.drawable.baseline_account_circle_24)
        personal.setOnClickListener {
            val intent = Intent(this, PersonalDetailsActivity::class.java)
            intent.putExtra("USERNAME", username)
            intent.putExtra("ROLE", "teacher")
            startActivity(intent)
        }

        // Change Password
        val password = findViewById<View>(R.id.menuChangePassword)
        password.findViewById<TextView>(R.id.tvMenuTitle).text = getString(R.string.change_password)
        password.findViewById<android.widget.ImageView>(R.id.ivMenuIcon).setImageResource(R.drawable.ic_lock)
        password.setOnClickListener {
            val intent = Intent(this, ChangePasswordActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
        
        // Student Activity
        val studentActivity = findViewById<View>(R.id.menuStudentActivity)
        studentActivity.findViewById<TextView>(R.id.tvMenuTitle).text = "Student Activity"
        studentActivity.findViewById<android.widget.ImageView>(R.id.ivMenuIcon).setImageResource(R.drawable.ic_student)
        studentActivity.setOnClickListener {
            val intent = Intent(this, StudentListActivity::class.java)
            startActivity(intent)
        }
        
        // Settings
        val settings = findViewById<View>(R.id.menuSettings)
        settings.findViewById<TextView>(R.id.tvMenuTitle).text = getString(R.string.settings)
        settings.findViewById<android.widget.ImageView>(R.id.ivMenuIcon).setImageResource(android.R.drawable.ic_menu_preferences)
        settings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}
