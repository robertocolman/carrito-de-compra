package com.example.supermarketapp.ui.cart

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.supermarketapp.R

public class CartDetailFragmentDirections private constructor() {
  public companion object {
    public fun actionCartDetailFragmentToHistoryFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_cartDetailFragment_to_historyFragment)
  }
}
