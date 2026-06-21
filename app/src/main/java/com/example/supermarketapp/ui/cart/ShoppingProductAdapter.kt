package com.example.supermarketapp.ui.cart

import android.graphics.Color
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.R
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.data.entities.ProductStatus
import com.example.supermarketapp.databinding.ItemProductShoppingBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ShoppingProductAdapter(
    private val onStatusChange: (Product, ProductStatus) -> Unit,
    private val onPriceSet: (Product, Double?) -> Unit
) : ListAdapter<Product, ShoppingProductAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemProductShoppingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.tvProductName.text = product.name
            binding.tvProductName.setTextColor(Color.BLACK)

            // Show price if set
            if (product.price != null) {
                binding.tvPrice.text = "$${"%.2f".format(product.price)}"
                binding.tvPrice.visibility = View.VISIBLE
            } else {
                binding.tvPrice.visibility = View.GONE
            }

            // Visual state per status
            when (product.status) {
                ProductStatus.FOUND -> {
                    binding.tvProductName.paintFlags =
                        binding.tvProductName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    binding.root.alpha = 0.8f
                    binding.btnFound.setColorFilter(
                        ContextCompat.getColor(binding.root.context, R.color.green_check)
                    )
                    binding.btnNotFound.clearColorFilter()
                }
                ProductStatus.NOT_FOUND -> {
                    binding.tvProductName.paintFlags =
                        binding.tvProductName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    binding.root.alpha = 0.6f
                    binding.btnNotFound.setColorFilter(
                        ContextCompat.getColor(binding.root.context, R.color.red_cross)
                    )
                    binding.btnFound.clearColorFilter()
                }
                ProductStatus.PENDING -> {
                    binding.tvProductName.paintFlags =
                        binding.tvProductName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    binding.root.alpha = 1.0f
                    binding.btnFound.clearColorFilter()
                    binding.btnNotFound.clearColorFilter()
                }
            }

            binding.btnFound.setOnClickListener {
                val newStatus = if (product.status == ProductStatus.FOUND)
                    ProductStatus.PENDING else ProductStatus.FOUND
                onStatusChange(product, newStatus)
                if (newStatus == ProductStatus.FOUND) {
                    showPriceDialog(product)
                }
            }

            binding.btnNotFound.setOnClickListener {
                val newStatus = if (product.status == ProductStatus.NOT_FOUND)
                    ProductStatus.PENDING else ProductStatus.NOT_FOUND
                onStatusChange(product, newStatus)
            }

            binding.tvPrice.setOnClickListener {
                showPriceDialog(product)
            }
        }

        private fun showPriceDialog(product: Product) {
            val context = binding.root.context

            val editText = EditText(context).apply {
                hint = "Ej: 150.00"
                inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                setTextColor(Color.BLACK)
                setHintTextColor(Color.GRAY)
                product.price?.let { setText(it.toString()) }
                val pad = (16 * context.resources.displayMetrics.density).toInt()
                setPadding(pad, pad, pad, pad)
                setBackgroundResource(android.R.drawable.edit_text)
            }

            MaterialAlertDialogBuilder(context)
                .setTitle("Precio de ${product.name}")
                .setMessage("Ingresá el precio (opcional)")
                .setView(editText)
                .setPositiveButton("Guardar") { _, _ ->
                    val priceStr = editText.text.toString().trim()
                    val price = if (priceStr.isNotEmpty()) priceStr.toDoubleOrNull() else null
                    onPriceSet(product, price)
                }
                .setNegativeButton("Saltar", null)
                .show()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemProductShoppingBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(a: Product, b: Product) = a.id == b.id
        override fun areContentsTheSame(a: Product, b: Product) = a == b
    }
}