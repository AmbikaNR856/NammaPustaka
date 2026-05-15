package com.example.nammapustaka.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "author")
    val author: String,

    @ColumnInfo(name = "category")
    val category: String,

    @ColumnInfo(name = "image")
    val image: Int,

    @ColumnInfo(name = "available")
    val available: Boolean = true,

    @ColumnInfo(name = "qrCode")
    val qrCode: String = "",

    @ColumnInfo(name = "review")
    val review: String = "",

    @ColumnInfo(name = "rating")
    val rating: String = "",

    @ColumnInfo(name = "description")
    val description: String = ""
)
