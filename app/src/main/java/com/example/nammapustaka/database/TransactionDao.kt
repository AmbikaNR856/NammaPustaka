package com.example.nammapustaka.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.nammapustaka.model.Transaction

@Dao
interface TransactionDao {

    @Insert
    suspend fun insertTransaction(transaction: Transaction)

    @Update
    suspend fun updateTransaction(transaction: Transaction)

    @Query("SELECT * FROM transactions")
    fun getAllTransactions(): LiveData<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE returned = 0")
    fun getPendingTransactions(): LiveData<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE studentName = :studentName AND bookTitle = :bookTitle AND returned = 0 LIMIT 1")
    suspend fun getPendingTransaction(studentName: String, bookTitle: String): Transaction?
}