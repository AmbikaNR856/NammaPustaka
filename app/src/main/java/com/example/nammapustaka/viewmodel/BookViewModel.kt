package com.example.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Book
import com.example.nammapustaka.repository.BookRepository
import kotlinx.coroutines.launch

class BookViewModel(application: Application)
    : AndroidViewModel(application) {

    private val repository: BookRepository

    val allBooks: LiveData<List<Book>>

    init {
        val dao = AppDatabase.getDatabase(application).bookDao()
        repository = BookRepository(dao)
        allBooks = repository.getAllBooks()
    }

    fun insertBook(book: Book) {
        viewModelScope.launch {
            repository.insertBook(book)
        }
    }

    fun insertBooks(books: List<Book>) {
        viewModelScope.launch {
            repository.insertBooks(books)
        }
    }
}
