package com.example.supermarketapp.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.R
import com.example.supermarketapp.data.entities.Cart
import com.example.supermarketapp.data.entities.ProductStatus
import com.example.supermarketapp.databinding.FragmentCartDetailBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CartDetailFragment : Fragment() {

    private var _binding: FragmentCartDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private val args: CartDetailFragmentArgs by navArgs()
    private lateinit var adapter: ShoppingProductAdapter
    private var currentCart: Cart? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cartId = args.cartId

        adapter = ShoppingProductAdapter(
            onStatusChange = { product, status ->
                viewModel.updateProduct(product.copy(status = status))
            },
            onPriceSet = { product, price ->
                viewModel.updateProduct(product.copy(price = price))
            }
        )

        binding.rvShoppingProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvShoppingProducts.adapter = adapter

        viewModel.getProductsByCart(cartId).observe(viewLifecycleOwner) { products ->
            adapter.submitList(products)

            val found = products.count { it.status == ProductStatus.FOUND }
            val notFound = products.count { it.status == ProductStatus.NOT_FOUND }
            val pending = products.count { it.status == ProductStatus.PENDING }
            binding.tvProgress.text = "✅ $found  ❌ $notFound  ⏳ $pending"

            val total = products.filter { it.price != null }.sumOf { it.price ?: 0.0 }
            if (total > 0) {
                binding.tvTotal.text = "Total: $${"%.2f".format(total)}"
                binding.tvTotal.visibility = View.VISIBLE
            } else {
                binding.tvTotal.visibility = View.GONE
            }
        }

        val profileId = viewModel.currentProfileId.value
            ?: viewModel.preferencesManager.currentProfileId

        viewModel.getActiveCartsByProfile(profileId).observe(viewLifecycleOwner) { carts ->
            currentCart = carts.find { it.id == cartId }
        }

        binding.btnFinishCart.setOnClickListener {
            confirmFinish(cartId)
        }
    }

    private fun confirmFinish(cartId: Long) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Finalizar carrito")
            .setMessage("¿Querés guardar este carrito en el historial?")
            .setPositiveButton("Finalizar") { _, _ ->
                val cart = currentCart
                if (cart != null) {
                    viewModel.finishCart(cart)
                } else {
                    // Buscar en la lista activa por si no cargó aún
                    val profileId = viewModel.preferencesManager.currentProfileId
                    viewModel.getActiveCartsByProfile(profileId).value
                        ?.find { it.id == cartId }
                        ?.let { viewModel.finishCart(it) }
                }
                // Navegar al historial limpiando el backstack hasta cartFragment
                findNavController().navigate(
                    R.id.historyFragment,
                    null,
                    androidx.navigation.NavOptions.Builder()
                        .setPopUpTo(R.id.cartFragment, true)
                        .build()
                )
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
