package com.example.booklibrary.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val author: String,
    val genre: String,
    val year: Int,
    val isRead: Boolean = false,
    val rating: Int = 0
)
