package com.example.supermarketapp.ui.cart

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.supermarketapp.R
import kotlin.Int
import kotlin.Long

public class AddProductsFragmentDirections private constructor() {
  private data class ActionAddProductsFragmentToCartDetailFragment(
    public val cartId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_addProductsFragment_to_cartDetailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("cartId", this.cartId)
        return result
      }
  }

  public companion object {
    public fun actionAddProductsFragmentToCartDetailFragment(cartId: Long): NavDirections =
        ActionAddProductsFragmentToCartDetailFragment(cartId)
  }
}
