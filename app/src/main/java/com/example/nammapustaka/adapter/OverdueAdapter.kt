package com.example.nammapustaka.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.model.Book

class OverdueAdapter(
    private val list: List<Book>
) : RecyclerView.Adapter<OverdueAdapter.OverdueViewHolder>() {

    class OverdueViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivOverdueBookCover)
        val title: TextView = view.findViewById(R.id.tvOverdueBookTitle)
        val issuedTo: TextView = view.findViewById(R.id.tvIssuedTo)
        val dueDate: TextView = view.findViewById(R.id.tvDueDate)
        val overdueDays: TextView = view.findViewById(R.id.tvOverdueDays)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OverdueViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_overdue_book, parent, false)
        return OverdueViewHolder(view)
    }

    override fun onBindViewHolder(holder: OverdueViewHolder, position: Int) {
        val book = list[position]
        holder.img.setImageResource(book.image)
        holder.title.text = book.title
        
        // Dummy data for visual representation as per design
        val names = listOf("Rahul", "Ananya", "Sneha")
        val dates = listOf("10 May 2025", "12 May 2025", "08 May 2025")
        val days = listOf(5, 3, 7)
        
        holder.issuedTo.text = "Issued to: ${names[position % names.size]}"
        holder.dueDate.text = "Due Date: ${dates[position % dates.size]}"
        holder.overdueDays.text = "Overdue by ${days[position % days.size]} days"
    }

    override fun getItemCount() = list.size
}
