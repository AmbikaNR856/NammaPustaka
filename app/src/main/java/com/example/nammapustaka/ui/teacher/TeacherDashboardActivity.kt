package com.example.nammapustaka.ui.teacher

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammapustaka.R
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TeacherDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_dashboard)

        setupGridMenu()
        setupBottomNavigation()
        setupTopProfile()
    }

    private fun setupGridMenu() {
        val addBook = findViewById<MaterialCardView>(R.id.cardAddBook)
        val bookList = findViewById<MaterialCardView>(R.id.cardBookList)
        val issueBook = findViewById<MaterialCardView>(R.id.cardIssueBook)
        val returnBook = findViewById<MaterialCardView>(R.id.cardReturnBook)
        val reservations = findViewById<MaterialCardView>(R.id.cardReservations)
        val transactionHistory = findViewById<MaterialCardView>(R.id.cardTransactionHistory)

        addBook.setOnClickListener {
            startActivity(Intent(this, AddBookActivity::class.java))
        }

        bookList.setOnClickListener {
            startActivity(Intent(this, BookListActivity::class.java))
        }

        issueBook.setOnClickListener {
            startActivity(Intent(this, IssueBookActivity::class.java))
        }

        returnBook.setOnClickListener {
            startActivity(Intent(this, ReturnBookActivity::class.java))
        }

        reservations.setOnClickListener {
            startActivity(Intent(this, TeacherReservationsActivity::class.java))
        }

        transactionHistory.setOnClickListener {
            startActivity(Intent(this, TransactionHistoryActivity::class.java))
        }
    }

    private fun setupTopProfile() {
        findViewById<MaterialCardView>(R.id.cardProfileTop).setOnClickListener {
            val username = intent.getStringExtra("USERNAME") ?: "Teacher"
            val intent = Intent(this, TeacherProfileActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }

    private fun setupBottomNavigation() {
        val currentUsername = intent.getStringExtra("USERNAME") ?: "Teacher"



        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            // Already here
        }

        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener {
            val nextIntent = Intent(this, StudentListActivity::class.java)
            nextIntent.putExtra("USERNAME", currentUsername)
            startActivity(nextIntent)
        }

        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            val nextIntent = Intent(this, QrScannerActivity::class.java)
            nextIntent.putExtra("USERNAME", currentUsername)
            startActivity(nextIntent)
        }

        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            startActivity(Intent(this, TeacherReservationsActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val nextIntent = Intent(this, TeacherProfileActivity::class.java)
            nextIntent.putExtra("USERNAME", currentUsername)
            startActivity(nextIntent)
        }
    }
}
