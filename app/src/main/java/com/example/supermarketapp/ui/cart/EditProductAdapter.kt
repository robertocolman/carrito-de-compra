package com.example.supermarketapp.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.databinding.ItemProductEditBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import android.widget.EditText

class EditProductAdapter(
    private val onDelete: (Product) -> Unit,
    private val onEdit: (Product, String) -> Unit
) : ListAdapter<Product, EditProductAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemProductEditBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(product: Product) {
            binding.tvProductName.text = product.name
            binding.btnDelete.setOnClickListener { onDelete(product) }
            binding.btnEdit.setOnClickListener {
                val context = binding.root.context
                val editText = EditText(context).apply {
                    setText(product.name)
                    selectAll()
                }
                MaterialAlertDialogBuilder(context)
                    .setTitle("Editar producto")
                    .setView(editText)
                    .setPositiveButton("Guardar") { _, _ ->
                        val newName = editText.text.toString().trim()
                        if (newName.isNotEmpty()) onEdit(product, newName)
                    }
                    .setNegativeButton("Cancelar", null)
                    .show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemProductEditBinding.inflate(LayoutInflater.from(parent.context), parent, false)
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
