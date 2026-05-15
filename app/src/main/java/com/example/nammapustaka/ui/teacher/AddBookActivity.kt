package com.example.nammapustaka.ui.teacher

import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.nammapustaka.R
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.viewmodel.BookViewModel

class AddBookActivity : AppCompatActivity() {

    private val bookViewModel: BookViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_book)

        val etTitle = findViewById<EditText>(R.id.etBookTitle)
        val etAuthor = findViewById<EditText>(R.id.etBookAuthor)
        val etCategory = findViewById<EditText>(R.id.etBookCategory)
        val etQrCode = findViewById<EditText>(R.id.etQrCode)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val etReview = findViewById<EditText>(R.id.etReview)
        val etRating = findViewById<EditText>(R.id.etRating)
        val btnSave = findViewById<Button>(R.id.btnSaveBook)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        // SAFER METHOD: Auto-fill QR Code if passed from scanner
        val scannedQr = intent.getStringExtra("SCANNED_QR")
        if (!scannedQr.isNullOrEmpty()) {
            etQrCode.setText(scannedQr)
            Toast.makeText(this, "Scan successful! Complete the details to register.", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener { finish() }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val author = etAuthor.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val qrCode = etQrCode.text.toString().trim()
            
            if (title.isEmpty() || author.isEmpty() || qrCode.isEmpty()) {
                Toast.makeText(this, "Title, Author and QR Code are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val book = Book(
                title = title,
                author = author,
                category = category,
                image = R.drawable.book_placeholder,
                available = true,
                qrCode = qrCode,
                review = etReview.text.toString().trim(),
                rating = etRating.text.toString().trim().ifEmpty { "0.0" },
                description = etDescription.text.toString().trim()
            )

            bookViewModel.insertBook(book)
            Toast.makeText(this, "Book registered successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
