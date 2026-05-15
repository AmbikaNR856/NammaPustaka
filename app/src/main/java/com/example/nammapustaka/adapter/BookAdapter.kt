package com.example.nammapustaka.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nammapustaka.R
import com.example.nammapustaka.model.Book

class BookAdapter(
    private var list: List<Book>,
    private val layoutId: Int = R.layout.item_book,
    private val listener: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivBookCover: ImageView? = view.findViewById(R.id.ivBookCover)
        val tvBookTitle: TextView? = view.findViewById(R.id.tvBookTitle)
        val tvBookAuthor: TextView? = view.findViewById(R.id.tvBookAuthor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(layoutId, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        if (position >= list.size) return
        val book = list[position]
        
        holder.tvBookTitle?.text = book.title
        holder.tvBookAuthor?.text = book.author
        
        book.image.let {
            if (it != 0) {
                holder.ivBookCover?.setImageResource(it)
            } else {
                holder.ivBookCover?.setImageResource(R.drawable.book_placeholder)
            }
        }
        
        holder.itemView.setOnClickListener {
            listener(book)
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<Book>) {
        // Create a copy to avoid ConcurrentModificationException if the original list is cleared
        this.list = ArrayList(newList)
        notifyDataSetChanged()
    }
}
