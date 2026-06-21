package com.example.supermarketapp.ui.profile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.data.entities.Profile
import com.example.supermarketapp.databinding.ItemProfileSelectBinding

class ProfileSelectAdapter(
    private val onSelect: (Profile) -> Unit,
    private val onDelete: (Profile) -> Unit
) : ListAdapter<Profile, ProfileSelectAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemProfileSelectBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(profile: Profile) {
            binding.tvProfileName.text = profile.name

            val resId = binding.root.context.resources.getIdentifier(
                profile.avatarResName, "drawable", binding.root.context.packageName
            )
            if (resId != 0) {
                binding.ivAvatar.setImageResource(resId)
                binding.ivAvatar.visibility = View.VISIBLE
                binding.tvInitial.visibility = View.GONE
            } else {
                binding.tvInitial.text = profile.name.first().uppercase()
                binding.tvInitial.visibility = View.VISIBLE
                binding.ivAvatar.visibility = View.GONE
            }

            binding.root.setOnClickListener { onSelect(profile) }
            binding.btnDeleteProfile.setOnClickListener { onDelete(profile) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemProfileSelectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Profile>() {
        override fun areItemsTheSame(a: Profile, b: Profile) = a.id == b.id
        override fun areContentsTheSame(a: Profile, b: Profile) = a == b
    }
}