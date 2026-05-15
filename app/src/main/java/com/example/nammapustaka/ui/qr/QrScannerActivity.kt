package com.example.nammapustaka.ui.qr

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.nammapustaka.R
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.model.Transaction
import com.example.nammapustaka.ui.bookdetails.BookDetailsActivity
import com.example.nammapustaka.ui.teacher.AddBookActivity
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class QrScannerActivity : AppCompatActivity() {

    private lateinit var cvResult: View
    private lateinit var tvQrResult: TextView
    private lateinit var tvBookName: TextView
    private lateinit var btnProcess: Button
    private lateinit var btnCancel: Button
    
    private var scannedBook: Book? = null
    private var lastScannedQr: String? = null

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) startScanner() else finish()
        }

    private val barcodeLauncher: ActivityResultLauncher<ScanOptions> = 
        registerForActivityResult(ScanContract()) { result: ScanIntentResult ->
            if (result.contents != null) {
                handleScannedResult(result.contents.trim())
            } else if (cvResult.visibility != View.VISIBLE) {
                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qr_scanner)

        cvResult = findViewById(R.id.cvResult)
        tvQrResult = findViewById(R.id.tvQrResult)
        tvBookName = findViewById(R.id.tvBookName)
        btnProcess = findViewById(R.id.btnProcess)
        btnCancel = findViewById(R.id.btnCancel)

        btnCancel.setOnClickListener {
            cvResult.visibility = View.GONE
            startScanner()
        }

        btnProcess.setOnClickListener {
            if (scannedBook != null) {
                processTransaction(scannedBook!!)
            } else if (lastScannedQr != null) {
                // SAFER METHOD: Go to Add Book screen with the scanned ID
                val intent = Intent(this, AddBookActivity::class.java)
                intent.putExtra("SCANNED_QR", lastScannedQr)
                startActivity(intent)
            }
        }

        checkCameraPermission()
    }

    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) 
            == PackageManager.PERMISSION_GRANTED) {
            startScanner()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun startScanner() {
        val options = ScanOptions()
        options.setPrompt("Align QR code inside the frame")
        options.setBeepEnabled(true)
        options.setOrientationLocked(true)
        options.setCaptureActivity(CaptureActivityPortrait::class.java)
        barcodeLauncher.launch(options)
    }

    private fun handleScannedResult(contents: String) {
        lastScannedQr = contents
        tvQrResult.text = "Scanned ID: $contents"
        tvBookName.text = "Searching library database..."
        cvResult.visibility = View.VISIBLE
        btnProcess.isEnabled = false
        
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(this@QrScannerActivity)
            val book = withContext(Dispatchers.IO) { db.bookDao().getBookByQrCode(contents) }

            if (book != null) {
                scannedBook = book
                tvBookName.text = "Book Found: ${book.title}"
                btnProcess.text = "Confirm & Borrow"
                btnProcess.isEnabled = true
            } else {
                scannedBook = null
                tvBookName.text = "Book not found in database."
                btnProcess.text = "Register This Book"
                btnProcess.isEnabled = true
            }
        }
    }

    private fun processTransaction(book: Book) {
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(this@QrScannerActivity)
            withContext(Dispatchers.IO) {
                db.bookDao().updateBook(book.copy(available = false))
                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                db.transactionDao().insertTransaction(Transaction(
                    studentName = intent.getStringExtra("USERNAME") ?: "User",
                    bookTitle = book.title,
                    issueDate = sdf.format(Date()),
                    dueDate = sdf.format(Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 14) }.time),
                    returned = false
                ))
            }
            Toast.makeText(this@QrScannerActivity, "Borrowing successful!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
