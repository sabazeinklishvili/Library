package com.example.booklibrary.ui.add

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class AddEditBookFragmentArgs(
  public val bookId: Long = 0L,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("bookId", this.bookId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("bookId", this.bookId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): AddEditBookFragmentArgs {
      bundle.setClassLoader(AddEditBookFragmentArgs::class.java.classLoader)
      val __bookId : Long
      if (bundle.containsKey("bookId")) {
        __bookId = bundle.getLong("bookId")
      } else {
        __bookId = 0L
      }
      return AddEditBookFragmentArgs(__bookId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): AddEditBookFragmentArgs {
      val __bookId : Long?
      if (savedStateHandle.contains("bookId")) {
        __bookId = savedStateHandle["bookId"]
        if (__bookId == null) {
          throw IllegalArgumentException("Argument \"bookId\" of type long does not support null values")
        }
      } else {
        __bookId = 0L
      }
      return AddEditBookFragmentArgs(__bookId)
    }
  }
}
