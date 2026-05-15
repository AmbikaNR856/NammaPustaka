package com.example.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Transaction
import com.example.nammapustaka.repository.TransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application)
    : AndroidViewModel(application) {

    private val repository: TransactionRepository

    val allTransactions: LiveData<List<Transaction>>

    val pendingTransactions: LiveData<List<Transaction>>

    init {

        val dao = AppDatabase
            .getDatabase(application)
            .transactionDao()

        repository = TransactionRepository(dao)

        allTransactions = repository.getAllTransactions()

        pendingTransactions = repository.getPendingTransactions()
    }

    fun insertTransaction(transaction: Transaction) {

        viewModelScope.launch {
            repository.insertTransaction(transaction)
        }
    }

    fun updateTransaction(transaction: Transaction) {

        viewModelScope.launch {
            repository.updateTransaction(transaction)
        }
    }
}