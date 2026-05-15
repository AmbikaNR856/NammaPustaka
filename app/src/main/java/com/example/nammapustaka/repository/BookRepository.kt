package com.example.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.example.nammapustaka.database.BookDao
import com.example.nammapustaka.model.Book

class BookRepository(private val bookDao: BookDao) {

    fun getAllBooks(): LiveData<List<Book>> {
        return bookDao.getAllBooks()
    }

    suspend fun insertBook(book: Book) {
        bookDao.insertBook(book)
    }

    suspend fun insertBooks(books: List<Book>) {
        bookDao.insertBooks(books)
    }
}
