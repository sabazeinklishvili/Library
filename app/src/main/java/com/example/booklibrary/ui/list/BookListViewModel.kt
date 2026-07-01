package com.example.booklibrary.ui.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.booklibrary.BookLibraryApp
import com.example.booklibrary.data.entity.Book
import com.example.booklibrary.data.repository.SortType
import kotlinx.coroutines.launch

class BookListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as BookLibraryApp).repository
    private val sortPreferences = (application as BookLibraryApp).sortPreferences

    private val searchQuery = MutableLiveData("")

    val sortType: LiveData<SortType> = sortPreferences.sortType.asLiveData()

    val books: LiveData<List<Book>> = MediatorLiveData<List<Book>>().apply {
        var booksSource: LiveData<List<Book>>? = null

        fun updateSource() {
            booksSource?.let { removeSource(it) }
            val query = searchQuery.value.orEmpty()
            booksSource = if (query.isBlank()) {
                val sort = sortType.value ?: SortType.TITLE
                repository.getBooks(sort).asLiveData()
            } else {
                repository.searchBooks(query).asLiveData()
            }
            booksSource?.let { source ->
                addSource(source) { value = it }
            }
        }

        addSource(searchQuery) { updateSource() }
        addSource(sortType) {
            if (searchQuery.value.isNullOrBlank()) {
                updateSource()
            }
        }

        updateSource()
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun setSortType(sortType: SortType) {
        viewModelScope.launch {
            sortPreferences.setSortType(sortType)
        }
    }

    fun deleteBook(book: Book) {
        viewModelScope.launch {
            repository.deleteBook(book)
        }
    }
}
