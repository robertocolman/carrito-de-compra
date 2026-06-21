package com.example.supermarketapp.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()
    private lateinit var adapter: HistoryCartAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = HistoryCartAdapter(
            onOpen = { cart ->
                findNavController().navigate(
                    HistoryFragmentDirections.actionHistoryFragmentToHistoryDetailFragment(cart.id)
                )
            }
        )

        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHistory.adapter = adapter

        viewModel.currentProfileId.observe(viewLifecycleOwner) { profileId ->
            if (profileId != null && profileId != -1L) {
                viewModel.getFinishedCartsByProfile(profileId).observe(viewLifecycleOwner) { carts ->
                    adapter.submitList(carts)
                    binding.tvNoHistory.visibility = if (carts.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvHistory.visibility = if (carts.isEmpty()) View.GONE else View.VISIBLE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
