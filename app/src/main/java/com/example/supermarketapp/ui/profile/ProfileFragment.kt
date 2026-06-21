package com.example.supermarketapp.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.supermarketapp.AppViewModel
import com.example.supermarketapp.SplashActivity
import com.example.supermarketapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.currentProfileId.observe(viewLifecycleOwner) { profileId ->
            viewModel.allProfiles.observe(viewLifecycleOwner) { profiles ->
                val profile = profiles.find { it.id == profileId } ?: return@observe
                binding.tvProfileName.text = profile.name

                // Mostrar avatar
                val resId = requireContext().resources.getIdentifier(
                    profile.avatarResName, "drawable", requireContext().packageName
                )
                if (resId != 0) {
                    binding.ivProfileAvatar.setImageResource(resId)
                    binding.ivProfileAvatar.visibility = View.VISIBLE
                    binding.tvProfileInitial.visibility = View.GONE
                } else {
                    binding.tvProfileInitial.text = profile.name.first().uppercase()
                    binding.tvProfileInitial.visibility = View.VISIBLE
                    binding.ivProfileAvatar.visibility = View.GONE
                }
            }
        }

        binding.btnChangeProfile.setOnClickListener {
            viewModel.preferencesManager.clearCurrentProfile()
            startActivity(Intent(requireContext(), SplashActivity::class.java))
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}