package com.example.supermarketapp.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.R
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.databinding.FragmentAddProductsBinding

class AddProductsFragment : Fragment() {

    private var _binding: FragmentAddProductsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private val args: AddProductsFragmentArgs by navArgs()
    private lateinit var adapter: EditProductAdapter
    private var currentProducts: List<Product> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddProductsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cartId = args.cartId

        adapter = EditProductAdapter(
            onDelete = { product -> viewModel.deleteProduct(product) },
            onEdit = { product, newName ->
                viewModel.updateProduct(product.copy(name = newName))
            }
        )

        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProducts.adapter = adapter

        viewModel.getProductsByCart(cartId).observe(viewLifecycleOwner) { products ->
            currentProducts = products ?: emptyList()
            adapter.submitList(currentProducts)
            binding.tvNoProducts.visibility =
                if (currentProducts.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.btnAddProduct.setOnClickListener {
            val name = binding.etProductName.text.toString().trim()
            if (name.isNotEmpty()) {
                viewModel.insertProduct(Product(cartId = cartId, name = name))
                binding.etProductName.setText("")
            } else {
                Toast.makeText(requireContext(), "Escribí el nombre del producto", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnFinishAdding.setOnClickListener {
            if (currentProducts.isEmpty()) {
                Toast.makeText(requireContext(), "Agregá al menos un producto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            findNavController().navigate(
                R.id.cartFragment,
                null,
                androidx.navigation.NavOptions.Builder()
                    .setPopUpTo(R.id.cartFragment, true)
                    .build()
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}