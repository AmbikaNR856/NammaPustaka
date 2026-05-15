package com.example.nammapustaka.ui.teacher

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.BookAdapter
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.ui.bookdetails.BookDetailsActivity
import com.example.nammapustaka.ui.mybooks.MyBooksActivity
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.example.nammapustaka.ui.student.StudentProfileActivity
import com.example.nammapustaka.viewmodel.BookViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class BookListActivity : AppCompatActivity() {

    private val bookViewModel: BookViewModel by viewModels()
    private var username: String = "Teacher"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_list)

        username = intent.getStringExtra("USERNAME") ?: "Teacher"

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerBookList)
        recyclerView.layoutManager = LinearLayoutManager(this)

        bookViewModel.allBooks.observe(this) { books ->
            recyclerView.adapter = BookAdapter(books) { book ->
                openBookDetails(book)
            }
        }

        setupBottomNavigation()
    }

    private fun openBookDetails(book: Book) {
        val intent = Intent(this, BookDetailsActivity::class.java)
        intent.putExtra("BOOK_TITLE", book.title)
        intent.putExtra("BOOK_AUTHOR", book.author)
        intent.putExtra("BOOK_CATEGORY", book.category)
        intent.putExtra("BOOK_IMAGE", book.image)
        intent.putExtra("BOOK_QR", book.qrCode)
        intent.putExtra("BOOK_REVIEW", book.review)
        intent.putExtra("BOOK_DESCRIPTION", book.description)
        intent.putExtra("BOOK_RATING", book.rating)
        intent.putExtra("USERNAME", username)
        startActivity(intent)
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, TeacherDashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener {
            val intent = Intent(this, StudentListActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            val intent = Intent(this, QrScannerActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            val intent = Intent(this, TeacherReservationsActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val intent = Intent(this, TeacherProfileActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }
}
