package com.example.booklibrary.ui.list

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.booklibrary.R
import kotlin.Int
import kotlin.Long

public class BookListFragmentDirections private constructor() {
  private data class ActionBookListToAddEditBook(
    public val bookId: Long = 0L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_bookList_to_addEditBook

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("bookId", this.bookId)
        return result
      }
  }

  public companion object {
    public fun actionBookListToAddEditBook(bookId: Long = 0L): NavDirections =
        ActionBookListToAddEditBook(bookId)
  }
}
