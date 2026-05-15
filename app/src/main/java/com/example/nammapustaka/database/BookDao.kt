package com.example.nammapustaka.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.nammapustaka.model.Book

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: Book)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooks(books: List<Book>)

    @Update
    suspend fun updateBook(book: Book)

    @Delete
    suspend fun deleteBook(book: Book)

    @Query("SELECT * FROM books")
    fun getAllBooks(): LiveData<List<Book>>

    @Query("SELECT * FROM books")
    suspend fun getAllBooksNonLive(): List<Book>

    @Query("SELECT * FROM books WHERE title = :title LIMIT 1")
    suspend fun getBookByTitle(title: String): Book?

    @Query("SELECT * FROM books WHERE LOWER(qrCode) = LOWER(:qrCode) LIMIT 1")
    suspend fun getBookByQrCode(qrCode: String): Book?
}
