package com.example.booklibrary.ui.add

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.booklibrary.BookLibraryApp
import com.example.booklibrary.data.entity.Book
import kotlinx.coroutines.launch

class AddEditBookViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as BookLibraryApp).repository

    private val _saveResult = MutableLiveData<SaveResult>()
    val saveResult: LiveData<SaveResult> = _saveResult

    private val _loadedBook = MutableLiveData<Book?>()
    val loadedBook: LiveData<Book?> = _loadedBook

    fun loadBook(bookId: Long) {
        if (bookId <= 0) {
            _loadedBook.value = null
            return
        }
        viewModelScope.launch {
            _loadedBook.value = repository.getBookById(bookId)
        }
    }

    fun saveBook(
        bookId: Long,
        title: String,
        author: String,
        genre: String,
        year: Int,
        isRead: Boolean,
        rating: Int
    ) {
        if (title.isBlank() || author.isBlank()) {
            _saveResult.value = SaveResult.Error("სათაური და ავტორი სავალდებულოა")
            return
        }
        if (year < 1000 || year > 2100) {
            _saveResult.value = SaveResult.Error("წელი არასწორია")
            return
        }

        viewModelScope.launch {
            val book = Book(
                id = bookId,
                title = title.trim(),
                author = author.trim(),
                genre = genre.trim().ifBlank { "უცნობი" },
                year = year,
                isRead = isRead,
                rating = rating.coerceIn(0, 5)
            )
            if (bookId > 0) {
                repository.updateBook(book)
            } else {
                repository.insertBook(book)
            }
            _saveResult.value = SaveResult.Success
        }
    }

    sealed class SaveResult {
        data object Success : SaveResult()
        data class Error(val message: String) : SaveResult()
    }
}
