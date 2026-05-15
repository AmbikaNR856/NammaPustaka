package com.example.nammapustaka.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val studentName: String,

    val bookTitle: String,

    val issueDate: String,

    val dueDate: String,

    val returned: Boolean = false
)