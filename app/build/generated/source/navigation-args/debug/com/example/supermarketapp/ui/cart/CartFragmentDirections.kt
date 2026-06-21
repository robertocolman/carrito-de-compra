package com.example.supermarketapp.ui.cart

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.supermarketapp.R
import kotlin.Int
import kotlin.Long

public class CartFragmentDirections private constructor() {
  private data class ActionCartFragmentToCartDetailFragment(
    public val cartId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_cartFragment_to_cartDetailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("cartId", this.cartId)
        return result
      }
  }

  public companion object {
    public fun actionCartFragmentToNewCartFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_cartFragment_to_newCartFragment)

    public fun actionCartFragmentToCartDetailFragment(cartId: Long): NavDirections =
        ActionCartFragmentToCartDetailFragment(cartId)
  }
}
