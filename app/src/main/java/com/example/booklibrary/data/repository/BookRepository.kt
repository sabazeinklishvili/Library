package com.example.booklibrary.data.repository

import com.example.booklibrary.data.dao.BookDao
import com.example.booklibrary.data.entity.Book
import kotlinx.coroutines.flow.Flow

enum class SortType {
    TITLE, AUTHOR, YEAR
}

class BookRepository(private val bookDao: BookDao) {

    fun getBooks(sortType: SortType): Flow<List<Book>> {
        return when (sortType) {
            SortType.TITLE -> bookDao.getAllBooksByTitle()
            SortType.AUTHOR -> bookDao.getAllBooksByAuthor()
            SortType.YEAR -> bookDao.getAllBooksByYear()
        }
    }

    fun searchBooks(query: String): Flow<List<Book>> = bookDao.searchBooks(query)

    suspend fun getBookById(id: Long): Book? = bookDao.getBookById(id)

    suspend fun insertBook(book: Book): Long = bookDao.insertBook(book)

    suspend fun updateBook(book: Book) = bookDao.updateBook(book)

    suspend fun deleteBook(book: Book) = bookDao.deleteBook(book)
}
