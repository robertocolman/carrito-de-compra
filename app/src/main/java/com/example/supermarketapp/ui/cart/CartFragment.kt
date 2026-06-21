package com.example.supermarketapp.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.databinding.FragmentCartBinding

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private lateinit var adapter: CartListAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CartListAdapter(
            onOpen = { cart ->
                viewModel.setCurrentCart(cart.id)
                findNavController().navigate(CartFragmentDirections.actionCartFragmentToCartDetailFragment(cart.id))
            },
            onDelete = { cart ->
                viewModel.deleteCart(cart)
            }
        )
        binding.rvCarts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCarts.adapter = adapter

        viewModel.currentProfileId.observe(viewLifecycleOwner) { profileId ->
            if (profileId != null && profileId != -1L) {
                viewModel.getActiveCartsByProfile(profileId).observe(viewLifecycleOwner) { carts ->
                    adapter.submitList(carts)
                    binding.tvNoCarts.visibility = if (carts.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvCarts.visibility = if (carts.isEmpty()) View.GONE else View.VISIBLE
                }
            }
        }

        binding.fabNewCart.setOnClickListener {
            findNavController().navigate(CartFragmentDirections.actionCartFragmentToNewCartFragment())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
