package com.example.nammapustaka.ui.teacher

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.nammapustaka.R
import com.example.nammapustaka.ui.mybooks.MyBooksActivity
import com.example.nammapustaka.ui.student.StudentProfileActivity
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TransactionHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaction_history)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, TeacherDashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java)
            intent.putExtra("SELECT_TAB", 0)
            startActivity(intent)
        }

        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            startActivity(Intent(this, QrScannerActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java)
            intent.putExtra("SELECT_TAB", 1)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val intent = Intent(this, StudentProfileActivity::class.java)
            intent.putExtra("USERNAME", "Teacher")
            startActivity(intent)
        }
    }
}
