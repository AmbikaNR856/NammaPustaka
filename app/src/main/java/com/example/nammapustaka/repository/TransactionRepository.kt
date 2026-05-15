package com.example.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.example.nammapustaka.database.TransactionDao
import com.example.nammapustaka.model.Transaction

class TransactionRepository(
    private val transactionDao: TransactionDao
) {

    fun getAllTransactions(): LiveData<List<Transaction>> {
        return transactionDao.getAllTransactions()
    }

    fun getPendingTransactions(): LiveData<List<Transaction>> {
        return transactionDao.getPendingTransactions()
    }

    suspend fun insertTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: Transaction) {
        transactionDao.updateTransaction(transaction)
    }
}