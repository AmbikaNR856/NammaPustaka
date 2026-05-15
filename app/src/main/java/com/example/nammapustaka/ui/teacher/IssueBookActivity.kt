package com.example.nammapustaka.ui.teacher

import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.nammapustaka.R
import com.example.nammapustaka.model.Transaction
import com.example.nammapustaka.viewmodel.TransactionViewModel

class IssueBookActivity : AppCompatActivity() {

    private val transactionViewModel: TransactionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_issue_book)

        val etStudent = findViewById<EditText>(R.id.etStudentName)
        val etBook = findViewById<EditText>(R.id.etBookTitle)
        val etIssue = findViewById<EditText>(R.id.etIssueDate)
        val etDue = findViewById<EditText>(R.id.etDueDate)

        val btnIssue = findViewById<Button>(R.id.btnIssueBook)

        btnIssue.setOnClickListener {

            val transaction = Transaction(
                studentName = etStudent.text.toString(),
                bookTitle = etBook.text.toString(),
                issueDate = etIssue.text.toString(),
                dueDate = etDue.text.toString()
            )

            transactionViewModel.insertTransaction(transaction)

            Toast.makeText(
                this,
                "Book Issued Successfully",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}