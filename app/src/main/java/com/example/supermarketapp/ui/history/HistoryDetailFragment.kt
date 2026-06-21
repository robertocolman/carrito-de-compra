package com.example.supermarketapp.ui.history

import android.graphics.Paint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.data.entities.ProductStatus
import com.example.supermarketapp.databinding.FragmentHistoryDetailBinding
import com.example.supermarketapp.databinding.ItemProductHistoryBinding
import com.example.supermarketapp.utils.DateUtils

class HistoryDetailFragment : Fragment() {

    private var _binding: FragmentHistoryDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private val args: HistoryDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cartId = args.cartId

        val adapter = HistoryProductAdapter()
        binding.rvHistoryProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHistoryProducts.adapter = adapter

        // Load cart info
        viewModel.currentProfileId.value?.let { profileId ->
            viewModel.getFinishedCartsByProfile(profileId).observe(viewLifecycleOwner) { carts ->
                val cart = carts.find { it.id == cartId }
                cart?.let {
                    binding.tvCartTitle.text = it.name
                    binding.tvSupermarket.text = it.supermarket
                    binding.tvFinishedAt.text = "Finalizado: ${it.finishedAt?.let { ts -> DateUtils.formatDateTime(ts) } ?: "-"}"
                    binding.tvCreatedAt.text = "Creado: ${DateUtils.formatDateTime(it.createdAt)}"
                }
            }
        }

        viewModel.getProductsByCart(cartId).observe(viewLifecycleOwner) { products ->
            adapter.submitList(products)

            val found = products.count { it.status == ProductStatus.FOUND }
            val notFound = products.count { it.status == ProductStatus.NOT_FOUND }
            val total = products.filter { it.price != null }.sumOf { it.price ?: 0.0 }

            binding.tvStats.text = "✅ Encontrados: $found   ❌ No había: $notFound"
            if (total > 0) {
                binding.tvTotal.text = "Total gastado: $${String.format("%.2f", total)}"
                binding.tvTotal.visibility = View.VISIBLE
            } else {
                binding.tvTotal.visibility = View.GONE
            }
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class HistoryProductAdapter : ListAdapter<Product, HistoryProductAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemProductHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(product: Product) {
            binding.tvProductName.text = product.name
            when (product.status) {
                ProductStatus.FOUND -> {
                    binding.tvStatus.text = "✅"
                    binding.tvProductName.paintFlags = binding.tvProductName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                }
                ProductStatus.NOT_FOUND -> {
                    binding.tvStatus.text = "❌"
                    binding.tvProductName.paintFlags = binding.tvProductName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                }
                ProductStatus.PENDING -> {
                    binding.tvStatus.text = "⏳"
                }
            }
            if (product.price != null) {
                binding.tvPrice.text = "$${String.format("%.2f", product.price)}"
                binding.tvPrice.visibility = View.VISIBLE
            } else {
                binding.tvPrice.visibility = View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemProductHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(a: Product, b: Product) = a.id == b.id
        override fun areContentsTheSame(a: Product, b: Product) = a == b
    }
}
