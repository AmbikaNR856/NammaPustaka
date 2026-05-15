package com.example.nammapustaka.ui.teacher

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.viewmodel.TransactionViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ReturnBookActivity : AppCompatActivity() {

    private lateinit var transactionViewModel: TransactionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_return_book)

        transactionViewModel = ViewModelProvider(this)[TransactionViewModel::class.java]

        val etStudentName = findViewById<EditText>(R.id.etStudentName)
        val etBookTitle = findViewById<EditText>(R.id.etBookTitle)
        val btnReturn = findViewById<Button>(R.id.btnReturnBook)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        btnReturn.setOnClickListener {
            val studentName = etStudentName.text.toString().trim()
            val bookTitle = etBookTitle.text.toString().trim()

            if (studentName.isEmpty() || bookTitle.isEmpty()) {
                Toast.makeText(this, "Please enter both Student Name and Book Title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = AppDatabase.getDatabase(this)
            
            lifecycleScope.launch {
                val transaction = withContext(Dispatchers.IO) {
                    db.transactionDao().getPendingTransaction(studentName, bookTitle)
                }

                if (transaction != null) {
                    val updatedTransaction = transaction.copy(returned = true)
                    transactionViewModel.updateTransaction(updatedTransaction)
                    
                    Toast.makeText(this@ReturnBookActivity, "Book '$bookTitle' returned successfully by $studentName", Toast.LENGTH_LONG).show()
                    finish()
                } else {
                    Toast.makeText(this@ReturnBookActivity, "No pending issue found for this student and book", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
