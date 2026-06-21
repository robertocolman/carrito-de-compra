package com.example.supermarketapp.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.data.entities.Cart
import com.example.supermarketapp.databinding.FragmentNewCartBinding
import java.text.SimpleDateFormat
import java.util.*

class NewCartFragment : Fragment() {

    private var _binding: FragmentNewCartBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private var selectedSupermarket: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNewCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSupermarketSelection()
        binding.btnCreateCart.setOnClickListener { createCart() }
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }
    }

    private fun setupSupermarketSelection() {
        val supermarkets = listOf(
            binding.cardCucher to "Cuchermercado",
            binding.cardVital to "Vital",
            binding.cardCarrefour to "Carrefour",
            binding.cardOtros to "Otros"
        )
        supermarkets.forEach { (card, name) ->
            card.setOnClickListener {
                supermarkets.forEach { (c, _) -> c.strokeWidth = 0 }
                card.strokeWidth = 6
                selectedSupermarket = name
            }
        }
    }

    private fun createCart() {
        val supermarket = selectedSupermarket
        if (supermarket == null) {
            Toast.makeText(requireContext(), "Seleccioná un supermercado", Toast.LENGTH_SHORT).show()
            return
        }

        val profileId = viewModel.currentProfileId.value
            ?: viewModel.preferencesManager.currentProfileId

        if (profileId == -1L) {
            Toast.makeText(requireContext(), "Error: no hay perfil seleccionado", Toast.LENGTH_SHORT).show()
            return
        }

        val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        val cart = Cart(profileId = profileId, supermarket = supermarket, name = "Compras $dateStr")

        viewModel.insertCart(cart) { cartId ->
            if (isAdded) {
                // Ir a agregar productos
                findNavController().navigate(
                    NewCartFragmentDirections.actionNewCartFragmentToAddProductsFragment(cartId)
                )
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}