package com.example.nammapustaka.ui.profile

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.MyBooksAdapter
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Book

class MyActivityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_activity)

        val username = intent.getStringExtra("USERNAME") ?: ""
        val db = AppDatabase.getDatabase(this)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerActivity)
        recyclerView.layoutManager = LinearLayoutManager(this)

        db.transactionDao().getAllTransactions().observe(this) { transactions ->
            val userActivities = transactions.filter { it.studentName == username }
            val bookList = userActivities.map { 
                Book(
                    title = it.bookTitle, 
                    author = "Issued: ${it.issueDate}", 
                    image = R.drawable.book_placeholder, 
                    category = if (it.returned) "Returned" else "Active"
                )
            }
            recyclerView.adapter = MyBooksAdapter(bookList)
        }
    }
}
