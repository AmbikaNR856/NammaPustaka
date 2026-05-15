package com.example.nammapustaka.ui.teacher

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.adapter.StudentAdapter
import com.example.nammapustaka.database.AppDatabase

class StudentListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerStudents)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)
        
        // Observe both students and transactions to show issued books
        db.userDao().getAllStudents().observe(this) { students ->
            db.transactionDao().getAllTransactions().observe(this) { transactions ->
                recyclerView.adapter = StudentAdapter(students, transactions)
            }
        }
    }
}
