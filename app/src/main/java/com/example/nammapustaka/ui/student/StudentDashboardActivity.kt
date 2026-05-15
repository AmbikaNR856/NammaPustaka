package com.example.nammapustaka.ui.student

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.BookAdapter
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.ui.bookdetails.BookDetailsActivity
import com.example.nammapustaka.ui.mybooks.MyBooksActivity
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.example.nammapustaka.viewmodel.BookViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var popularAdapter: BookAdapter
    private lateinit var allBooksAdapter: BookAdapter

    private var fullBookList = mutableListOf<Book>()
    private val displayedBookList = mutableListOf<Book>()

    private var username: String = "Student"

    private val bookViewModel: BookViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_dashboard)

        username = intent.getStringExtra("USERNAME") ?: "Sneha"

        findViewById<TextView>(R.id.tvWelcome).text =
            getString(R.string.welcome_student)

        findViewById<TextView>(R.id.tvKeepReading).text =
            getString(R.string.keep_reading_knowledge)

        setupRecyclerViews()
        observeBooks()
        setupSearch()
        setupCategories()
        setupBottomNavigation()

        findViewById<ImageView>(R.id.ivNotification)
            .setOnClickListener {
                val intent = Intent(this, StudentProfileActivity::class.java)
                intent.putExtra("USERNAME", username)
                startActivity(intent)
            }
    }

    private fun observeBooks() {
        bookViewModel.allBooks.observe(this) { books ->
            if (books.isNullOrEmpty()) {
                prepopulateDatabase()
            } else {
                fullBookList.clear()
                fullBookList.addAll(books)
                displayedBookList.clear()
                displayedBookList.addAll(fullBookList)
                popularAdapter.updateList(displayedBookList.take(10))
                allBooksAdapter.updateList(displayedBookList)
            }
        }
    }

    private fun prepopulateDatabase() {
        val mockBooks = mutableListOf<Book>()
        val categories = listOf("Fiction", "Science", "History", "Stories", "Tech", "Math", "Literature")
        val authors = listOf("V.S. Naipaul", "R.K. Narayan", "Arundhati Roy", "Vikram Seth", "Chetan Bhagat", "J.K. Rowling", "Stephen King")
        
        // List of local images available in your drawable folder
        val bookImages = listOf(
            R.drawable.panchatantra,
            R.drawable.history_india,
            R.drawable.science_basics,
            R.drawable.kannada_stories
        )

        for (i in 1..50) {
            val title = "Library Book #$i"
            val imageResId = bookImages[i % bookImages.size] // Cycle through available images
            
            mockBooks.add(
                Book(
                    title = title,
                    author = authors[i % authors.size],
                    category = categories[i % categories.size],
                    image = imageResId,
                    available = true,
                    qrCode = "BOOK_QR_$i",
                    review = "Excellent reading material for book #$i. Highly recommended for students.",
                    rating = (3.5 + (i % 20) / 10.0).toString(),
                    description = "This book, $title, provides deep insights into ${categories[i % categories.size]} topics. It is a must-read for anyone interested in the subject."
                )
            )
        }

        mockBooks.add(
            Book(
                title = "Panchatantra Stories",
                author = "Vishnu Sharma",
                category = "Stories",
                image = R.drawable.panchatantra,
                available = true,
                qrCode = "QR_PANCHA_001",
                review = "Excellent moral stories that are timeless.",
                rating = "4.9",
                description = "Panchatantra is an ancient Indian collection of interrelated animal fables in Sanskrit verse and prose, arranged within a frame story."
            )
        )

        mockBooks.add(
            Book(
                title = "Science Basics",
                author = "Dr. ABC",
                category = "Science",
                image = R.drawable.science_basics,
                available = true,
                qrCode = "QR_SCIENCE_001",
                review = "A perfect guide for beginners in science.",
                rating = "4.7",
                description = "This book covers the fundamental principles of physics, chemistry, and biology in an easy-to-understand manner."
            )
        )

        mockBooks.add(
            Book(
                title = "History of India",
                author = "Prof. XYZ",
                category = "History",
                image = R.drawable.history_india,
                available = true,
                qrCode = "QR_HISTORY_001",
                review = "A comprehensive look at India's rich past.",
                rating = "4.8",
                description = "From ancient civilizations to the modern era, this book explores the significant events that shaped the Indian subcontinent."
            )
        )

        bookViewModel.insertBooks(mockBooks)
    }

    private fun setupRecyclerViews() {
        val recyclerPopular = findViewById<RecyclerView>(R.id.recyclerPopular)
        recyclerPopular.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        popularAdapter = BookAdapter(mutableListOf(), R.layout.item_book_horizontal) { book ->
            openBookDetails(book)
        }
        recyclerPopular.adapter = popularAdapter

        val recyclerAllBooks = findViewById<RecyclerView>(R.id.recyclerAllBooks)
        recyclerAllBooks.layoutManager = GridLayoutManager(this, 2)

        allBooksAdapter = BookAdapter(mutableListOf(), R.layout.item_book) { book ->
            openBookDetails(book)
        }
        recyclerAllBooks.adapter = allBooksAdapter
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

    private fun setupSearch() {
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterBooks(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupCategories() {
        findViewById<Button>(R.id.btnCategoryFiction).setOnClickListener { filterByCategory("Fiction") }
        findViewById<Button>(R.id.btnCategoryScience).setOnClickListener { filterByCategory("Science") }
        findViewById<Button>(R.id.btnCategoryHistory).setOnClickListener { filterByCategory("History") }
        findViewById<Button>(R.id.btnCategoryStories).setOnClickListener { filterByCategory("Stories") }
        findViewById<TextView>(R.id.tvViewAllCategories).setOnClickListener { resetFilter() }
    }

    private fun resetFilter() {
        displayedBookList.clear()
        displayedBookList.addAll(fullBookList)
        allBooksAdapter.updateList(displayedBookList)
        Toast.makeText(this, "Showing all books", Toast.LENGTH_SHORT).show()
    }

    private fun filterByCategory(category: String) {
        displayedBookList.clear()
        displayedBookList.addAll(fullBookList.filter { it.category == category })
        allBooksAdapter.updateList(displayedBookList)
        if (displayedBookList.isEmpty()) {
            Toast.makeText(this, "No books found in $category", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Showing $category books", Toast.LENGTH_SHORT).show()
        }
    }

    private fun filterBooks(query: String) {
        displayedBookList.clear()
        if (query.isEmpty()) {
            displayedBookList.addAll(fullBookList)
        } else {
            val lowerQuery = query.lowercase()
            displayedBookList.addAll(fullBookList.filter {
                it.title.lowercase().contains(lowerQuery) || it.author.lowercase().contains(lowerQuery)
            })
        }
        allBooksAdapter.updateList(displayedBookList)
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {}
        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java)
            intent.putExtra("SELECT_TAB", 0)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            val intent = Intent(this, QrScannerActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            val intent = Intent(this, MyBooksActivity::class.java)
            intent.putExtra("SELECT_TAB", 1)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val intent = Intent(this, StudentProfileActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }
}
