package com.example.nammapustaka.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.BookAdapter
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.ui.bookdetails.BookDetailsActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        val recycler = findViewById<RecyclerView>(R.id.recyclerBooks)
        recycler.layoutManager = GridLayoutManager(this, 2)

        val books = listOf(
            Book(title = "Panchatantra", author = "Author 1", image = R.drawable.panchatantra, category = "Fiction"),
            Book(title = "Science Basics", author = "Author 2", image = R.drawable.science_basics, category = "Science"),
            Book(title = "History of India", author = "Author 3", image = R.drawable.history_india, category = "History"),
            Book(title = "Nature World", author = "Author 4", image = R.drawable.kannada_stories, category = "Nature")
        )

        val adapter = BookAdapter(books) { book ->
            Toast.makeText(this, book.title, Toast.LENGTH_SHORT).show()
            val intent = Intent(this, BookDetailsActivity::class.java)
            intent.putExtra("BOOK_TITLE", book.title)
            startActivity(intent)
        }

        recycler.adapter = adapter
    }
}
