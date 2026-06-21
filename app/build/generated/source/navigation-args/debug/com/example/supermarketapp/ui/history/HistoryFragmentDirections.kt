package com.example.supermarketapp.ui.history

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.supermarketapp.R
import kotlin.Int
import kotlin.Long

public class HistoryFragmentDirections private constructor() {
  private data class ActionHistoryFragmentToHistoryDetailFragment(
    public val cartId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_historyFragment_to_historyDetailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("cartId", this.cartId)
        return result
      }
  }

  public companion object {
    public fun actionHistoryFragmentToHistoryDetailFragment(cartId: Long): NavDirections =
        ActionHistoryFragmentToHistoryDetailFragment(cartId)
  }
}
