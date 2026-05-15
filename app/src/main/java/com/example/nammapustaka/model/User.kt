package com.example.nammapustaka.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val username: String,

    val password: String,

    val role: String,

    val email: String? = null,

    val className: String? = null,
    
    val subject: String? = null,

    val phone: String? = null
)