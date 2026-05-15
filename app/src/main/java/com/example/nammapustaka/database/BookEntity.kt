package com.example.nammapustaka.database

import androidx.room.Entity
import androidx.room.PrimaryKey

// Deactivated to avoid conflict with com.example.nammapustaka.model.Book
// @Entity(tableName = "books")
data class BookEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,

    val author: String,

    val category: String,

    val image: Int,

    val description: String,

    val available: Boolean = true
)