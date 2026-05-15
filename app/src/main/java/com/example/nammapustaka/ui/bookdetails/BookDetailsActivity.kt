package com.example.nammapustaka.ui.bookdetails

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Reservation
import com.example.nammapustaka.ui.mybooks.MyBooksActivity
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.example.nammapustaka.ui.student.StudentProfileActivity
import com.example.nammapustaka.utils.QrCodeGenerator
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BookDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        // Extract data from Intent
        val bookTitle = intent.getStringExtra("BOOK_TITLE") ?: "Unknown Book"
        val bookAuthor = intent.getStringExtra("BOOK_AUTHOR") ?: "Unknown Author"
        val bookCategory = intent.getStringExtra("BOOK_CATEGORY") ?: "General"
        val bookImage = intent.getIntExtra("BOOK_IMAGE", R.drawable.book_placeholder)
        val qrValue = intent.getStringExtra("BOOK_QR") ?: "BOOK_DEFAULT"
        val bookReview = intent.getStringExtra("BOOK_REVIEW") ?: "No reviews yet."
        val bookDescription = intent.getStringExtra("BOOK_DESCRIPTION") ?: "No description available for this book."
        val bookRating = intent.getStringExtra("BOOK_RATING") ?: "4.5"
        val username = intent.getStringExtra("USERNAME") ?: "Student"

        // Find Views
        val ivCover = findViewById<ImageView>(R.id.ivDetailBookCover)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvAuthorCategory = findViewById<TextView>(R.id.tvDetailAuthorCategory)
        val tvReviewText = findViewById<TextView>(R.id.tvReview)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val ivQrCode = findViewById<ImageView>(R.id.ivQrCode)
        val tvRatingInfo = findViewById<TextView>(R.id.tvRatingInfo)

        // Set Data to Views
        tvTitle.text = bookTitle
        tvAuthorCategory.text = "$bookAuthor  •  $bookCategory"
        tvReviewText.text = bookReview
        tvDescription.text = bookDescription
        ivCover.setImageResource(if (bookImage != 0) bookImage else R.drawable.book_placeholder)
        
        // Dynamic Rating Display
        tvRatingInfo?.text = "$bookRating (120 Reviews)"

        // Generate dynamic QR Code
        val bitmap: Bitmap? = QrCodeGenerator.generateQrCode(qrValue)
        ivQrCode.setImageBitmap(bitmap)

        // Button Listeners
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<ImageButton>(R.id.btnFavorite).setOnClickListener {
            Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialButton>(R.id.btnReserve).setOnClickListener {
            reserveBook(username, bookTitle)
        }

        setupBottomNavigation(username)
    }

    private fun reserveBook(username: String, title: String) {
        val database = AppDatabase.getDatabase(this)
        val reservationDao = database.reservationDao()

        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                reservationDao.insertReservation(
                    Reservation(
                        studentName = username,
                        bookTitle = title,
                        status = "Pending"
                    )
                )
            }
            Toast.makeText(this@BookDetailsActivity, "Book Reserved Successfully!", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupBottomNavigation(username: String) {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java).apply {
                putExtra("SELECT_TAB", 0)
                putExtra("USERNAME", username)
            }
            startActivity(intent)
        }

        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            val intent = Intent(this, QrScannerActivity::class.java).apply {
                putExtra("USERNAME", username)
            }
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java).apply {
                putExtra("SELECT_TAB", 1)
                putExtra("USERNAME", username)
            }
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val intent = Intent(this, StudentProfileActivity::class.java).apply {
                putExtra("USERNAME", username)
            }
            startActivity(intent)
        }
    }
}
