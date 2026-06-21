package com.example.supermarketapp.ui.cart

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.supermarketapp.R
import kotlin.Int
import kotlin.Long

public class NewCartFragmentDirections private constructor() {
  private data class ActionNewCartFragmentToAddProductsFragment(
    public val cartId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_newCartFragment_to_addProductsFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("cartId", this.cartId)
        return result
      }
  }

  public companion object {
    public fun actionNewCartFragmentToAddProductsFragment(cartId: Long): NavDirections =
        ActionNewCartFragmentToAddProductsFragment(cartId)
  }
}
