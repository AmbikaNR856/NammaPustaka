package com.example.nammapustaka.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.model.Book

class MyBooksAdapter(
    private val list: List<Book>,
    private val listener: (Book) -> Unit = {}
) : RecyclerView.Adapter<MyBooksAdapter.MyViewHolder>() {

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivMyBookCover)
        val title: TextView = view.findViewById(R.id.tvMyBookTitle)
        val issuedDate: TextView = view.findViewById(R.id.tvIssuedDate)
        val status: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_my_book, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val book = list[position]
        holder.img.setImageResource(if (book.image != 0) book.image else R.drawable.book_placeholder)
        holder.title.text = book.title
        
        // Status display logic
        if (book.category == "Reserved") {
            holder.issuedDate.text = "Requested Reservation"
            holder.status.text = book.author // We stored status in author field for now
            holder.status.setTextColor(holder.itemView.context.getColor(R.color.primary))
        } else {
            holder.issuedDate.text = "Issued on: 10 May 2024"
            holder.status.text = if (position % 2 == 0) "On Time" else "Overdue"
            holder.status.setTextColor(
                if (position % 2 == 0) holder.itemView.context.getColor(R.color.green_ontime)
                else holder.itemView.context.getColor(R.color.red_overdue)
            )
        }

        holder.itemView.setOnClickListener {
            listener(book)
        }
    }

    override fun getItemCount() = list.size
}
