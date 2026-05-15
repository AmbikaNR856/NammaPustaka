package com.example.nammapustaka.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")
data class Reservation(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val studentName: String,

    val bookTitle: String,

    val status: String
)