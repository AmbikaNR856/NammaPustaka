package com.example.nammapustaka.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.model.User
import com.example.nammapustaka.model.Transaction
import java.text.SimpleDateFormat
import java.util.*

class StudentAdapter(
    private val students: List<User>,
    private val transactions: List<Transaction>
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvStudentName: TextView = view.findViewById(R.id.tvStudentName)
        val tvIssuedBooks: TextView = view.findViewById(R.id.tvIssuedBooks)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.tvStudentName.text = student.username
        
        val studentTransactions = transactions.filter { it.studentName == student.username && !it.returned }
        
        if (studentTransactions.isNotEmpty()) {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val currentDate = Date()
            
            val booksInfo = studentTransactions.map { trans ->
                var status = ""
                try {
                    val dueDate = sdf.parse(trans.dueDate)
                    if (dueDate != null && dueDate.before(currentDate)) {
                        status = " (OVERDUE)"
                    }
                } catch (e: Exception) { }
                "${trans.bookTitle}$status"
            }
            
            val fullText = "Issued: ${booksInfo.joinToString(", ")}"
            holder.tvIssuedBooks.text = fullText
            
            if (fullText.contains("OVERDUE")) {
                holder.tvIssuedBooks.setTextColor(Color.RED)
            } else {
                holder.tvIssuedBooks.setTextColor(Color.GRAY)
            }
        } else {
            holder.tvIssuedBooks.text = "Issued: None"
            holder.tvIssuedBooks.setTextColor(Color.GRAY)
        }
    }

    override fun getItemCount() = students.size
}
