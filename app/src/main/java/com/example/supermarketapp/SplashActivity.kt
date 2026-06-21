package com.example.supermarketapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.supermarketapp.data.entities.Profile
import com.example.supermarketapp.databinding.ActivitySplashBinding
import com.example.supermarketapp.databinding.DialogNewProfileBinding
import com.example.supermarketapp.ui.profile.ProfileSelectAdapter
import android.view.View

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: AppViewModel by viewModels()
    private lateinit var adapter: ProfileSelectAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        observeProfiles()
        setupButtons()
    }

    private fun setupRecyclerView() {
        adapter = ProfileSelectAdapter(
            onSelect = { profile ->
                viewModel.setCurrentProfile(profile.id)
                goToMain()
            },
            onDelete = { profile -> confirmDeleteProfile(profile) }
        )
        binding.rvProfiles.layoutManager = LinearLayoutManager(this)
        binding.rvProfiles.adapter = adapter
    }

    private fun observeProfiles() {
        viewModel.allProfiles.observe(this) { profiles ->
            adapter.submitList(profiles)
            if (profiles.isEmpty()) {
                binding.tvSelectProfile.text = "¡Bienvenido! Creá tu primer perfil"
                binding.tvNoProfiles.visibility = View.VISIBLE
                binding.rvProfiles.visibility = View.GONE
            } else {
                binding.tvSelectProfile.text = "Seleccioná tu perfil"
                binding.tvNoProfiles.visibility = View.GONE
                binding.rvProfiles.visibility = View.VISIBLE
            }
        }
    }

    private fun setupButtons() {
        binding.btnNewProfile.setOnClickListener { showNewProfileDialog() }
    }

    private fun showNewProfileDialog() {
        val dialogBinding = DialogNewProfileBinding.inflate(LayoutInflater.from(this))
        var selectedAvatar = "gato1"

        // Avatares
        val avatarMap = mapOf(
            dialogBinding.imgAvatar1 to "gato1",
            dialogBinding.imgAvatar2 to "gato2",
            dialogBinding.imgAvatar3 to "gato3"
        )
        val layoutMap = mapOf(
            dialogBinding.imgAvatar1 to dialogBinding.layoutAvatar1,
            dialogBinding.imgAvatar2 to dialogBinding.layoutAvatar2,
            dialogBinding.imgAvatar3 to dialogBinding.layoutAvatar3
        )

        fun selectAvatar(selected: ImageView) {
            avatarMap.forEach { (img, name) ->
                img.setBackgroundResource(
                    if (img == selected) R.drawable.avatar_border_selected
                    else R.drawable.avatar_border_unselected
                )
            }
            selectedAvatar = avatarMap[selected] ?: "gato1"
        }

        // Seleccionar gato1 por defecto
        dialogBinding.imgAvatar1.setBackgroundResource(R.drawable.avatar_border_selected)

        avatarMap.keys.forEach { imgView ->
            imgView.setOnClickListener { selectAvatar(imgView) }
        }

        AlertDialog.Builder(this)
            .setTitle("Nuevo Perfil")
            .setView(dialogBinding.root)
            .setPositiveButton("Crear") { _, _ ->
                val name = dialogBinding.etProfileName.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewModel.insertProfile(Profile(name = name, avatarResName = selectedAvatar)) { id ->
                        viewModel.setCurrentProfile(id)
                        goToMain()
                    }
                } else {
                    Toast.makeText(this, "Ingresá un nombre", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun confirmDeleteProfile(profile: Profile) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar perfil")
            .setMessage("¿Seguro que querés eliminar \"${profile.name}\"? Se borrarán todos sus carritos.")
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.deleteProfile(profile)
                Toast.makeText(this, "Perfil eliminado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}