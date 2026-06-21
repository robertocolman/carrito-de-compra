package com.example.supermarketapp.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.data.entities.Cart
import com.example.supermarketapp.databinding.ItemCartBinding
import com.example.supermarketapp.utils.DateUtils

class CartListAdapter(
    private val onOpen: (Cart) -> Unit,
    private val onDelete: (Cart) -> Unit
) : ListAdapter<Cart, CartListAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(cart: Cart) {
            binding.tvCartName.text = cart.name
            binding.tvSupermarket.text = cart.supermarket
            binding.tvCartDate.text = DateUtils.formatDateTime(cart.createdAt)
            binding.root.setOnClickListener { onOpen(cart) }
            binding.btnDeleteCart.setOnClickListener { onDelete(cart) }

            val superIcon = when (cart.supermarket) {
                "Cuchermercado" -> "🛒"
                "Vital" -> "🌿"
                "Carrefour" -> "🏪"
                else -> "🛍️"
            }
            binding.tvSuperIcon.text = superIcon
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Cart>() {
        override fun areItemsTheSame(a: Cart, b: Cart) = a.id == b.id
        override fun areContentsTheSame(a: Cart, b: Cart) = a == b
    }
}
