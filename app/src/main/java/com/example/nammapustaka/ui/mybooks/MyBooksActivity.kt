package com.example.nammapustaka.ui.mybooks

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.MyBooksAdapter
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.database.BookDao
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.model.Reservation
import com.example.nammapustaka.ui.bookdetails.BookDetailsActivity
import com.example.nammapustaka.ui.qr.QrScannerActivity
import com.example.nammapustaka.ui.student.StudentProfileActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MyBooksActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView
    private var username: String = "Student"
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_books)

        db = AppDatabase.getDatabase(this)
        username = intent.getStringExtra("USERNAME") ?: "Student"

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        recyclerView = findViewById(R.id.recyclerMyBooks)
        tvEmpty = findViewById(R.id.tvEmpty)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        setupTabs()
        setupBottomNavigation()
        
        val initialTab = intent.getIntExtra("SELECT_TAB", 0)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        tabLayout.getTabAt(initialTab)?.select()
        updateList(initialTab)
    }

    private fun updateList(position: Int) {
        when(position) {
            0 -> fetchMockIssuedBooks()
            1 -> observeReservations()
            2 -> fetchMockHistoryBooks()
        }
    }

    private fun fetchMockIssuedBooks() {
        lifecycleScope.launch {
            val bookDao: BookDao = db.bookDao()
            val allBooks = withContext(Dispatchers.IO) { bookDao.getAllBooksNonLive() }
            val displayBooks = allBooks.take(2)
            if (displayBooks.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                recyclerView.adapter = MyBooksAdapter(displayBooks) { book ->
                    openBookDetails(book)
                }
            }
        }
    }

    private fun fetchMockHistoryBooks() {
        lifecycleScope.launch {
            val bookDao: BookDao = db.bookDao()
            val allBooks = withContext(Dispatchers.IO) { bookDao.getAllBooksNonLive() }
            val displayBooks = if (allBooks.size > 2) listOf(allBooks[2]) else emptyList()
            if (displayBooks.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                recyclerView.adapter = MyBooksAdapter(displayBooks) { book ->
                    openBookDetails(book)
                }
            }
        }
    }

    private fun observeReservations() {
        db.reservationDao().getAllReservations().observe(this) { reservations: List<Reservation> ->
            val studentReservations = reservations.filter { it.studentName == username }
            if (studentReservations.isEmpty()) {
                recyclerView.visibility = View.GONE
                tvEmpty.visibility = View.VISIBLE
                tvEmpty.text = "No reservations found"
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                
                lifecycleScope.launch {
                    val reservedBookDetails = mutableListOf<Book>()
                    val bookDao: BookDao = db.bookDao()
                    for (res in studentReservations) {
                        val book = withContext(Dispatchers.IO) {
                            bookDao.getBookByTitle(res.bookTitle)
                        }
                        if (book != null) {
                            // Using a new Book object to avoid potential property mismatch during compilation
                            val updatedBook = Book(
                                id = book.id,
                                title = book.title,
                                author = "Status: ${res.status}",
                                category = "Reserved",
                                image = book.image,
                                available = book.available,
                                qrCode = book.qrCode,
                                review = book.review,
                                rating = book.rating,
                                description = book.description
                            )
                            reservedBookDetails.add(updatedBook)
                        }
                    }
                    
                    recyclerView.adapter = MyBooksAdapter(reservedBookDetails) { book ->
                        openBookDetails(book)
                    }
                }
            }
        }
    }

    private fun openBookDetails(scannedBook: Book) {
        lifecycleScope.launch {
            val bookDao: BookDao = db.bookDao()
            // Re-fetch original book to get real details
            val actualBook = withContext(Dispatchers.IO) {
                bookDao.getBookByTitle(scannedBook.title)
            } ?: scannedBook
            
            val intent = Intent(this@MyBooksActivity, BookDetailsActivity::class.java).apply {
                putExtra("BOOK_TITLE", actualBook.title)
                putExtra("BOOK_AUTHOR", actualBook.author)
                putExtra("BOOK_CATEGORY", actualBook.category)
                putExtra("BOOK_IMAGE", actualBook.image)
                putExtra("BOOK_QR", actualBook.qrCode)
                putExtra("BOOK_REVIEW", actualBook.review)
                putExtra("BOOK_DESCRIPTION", actualBook.description)
                putExtra("BOOK_RATING", actualBook.rating)
                putExtra("USERNAME", username)
            }
            startActivity(intent)
        }
    }

    private fun setupTabs() {
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.let { updateList(it.position) }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener { finish() }
        findViewById<LinearLayout>(R.id.navMyBooks).setOnClickListener { }
        findViewById<FloatingActionButton>(R.id.fabScanner).setOnClickListener {
            val intent = Intent(this, QrScannerActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
        findViewById<LinearLayout>(R.id.navReservations).setOnClickListener {
            val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
            tabLayout.getTabAt(1)?.select()
        }
        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            val intent = Intent(this, StudentProfileActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }
}
