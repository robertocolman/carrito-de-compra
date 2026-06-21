package com.example.supermarketapp.ui.history

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class HistoryDetailFragmentArgs(
  public val cartId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("cartId", this.cartId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("cartId", this.cartId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): HistoryDetailFragmentArgs {
      bundle.setClassLoader(HistoryDetailFragmentArgs::class.java.classLoader)
      val __cartId : Long
      if (bundle.containsKey("cartId")) {
        __cartId = bundle.getLong("cartId")
      } else {
        throw IllegalArgumentException("Required argument \"cartId\" is missing and does not have an android:defaultValue")
      }
      return HistoryDetailFragmentArgs(__cartId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): HistoryDetailFragmentArgs {
      val __cartId : Long?
      if (savedStateHandle.contains("cartId")) {
        __cartId = savedStateHandle["cartId"]
        if (__cartId == null) {
          throw IllegalArgumentException("Argument \"cartId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"cartId\" is missing and does not have an android:defaultValue")
      }
      return HistoryDetailFragmentArgs(__cartId)
    }
  }
}
