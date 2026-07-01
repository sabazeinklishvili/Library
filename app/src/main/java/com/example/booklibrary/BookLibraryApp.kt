package com.example.booklibrary

import android.app.Application
import com.example.booklibrary.data.database.BookDatabase
import com.example.booklibrary.data.preferences.SortPreferences
import com.example.booklibrary.data.repository.BookRepository

class BookLibraryApp : Application() {

    val database by lazy { BookDatabase.getInstance(this) }
    val sortPreferences by lazy { SortPreferences(this) }
    val repository by lazy { BookRepository(database.bookDao()) }
}
