package com.example.supermarketapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.supermarketapp.data.database.AppDatabase
import com.example.supermarketapp.data.database.AppRepository
import com.example.supermarketapp.data.entities.Cart
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.data.entities.Profile
import com.example.supermarketapp.utils.PreferencesManager
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository
    val preferencesManager: PreferencesManager

    private val _currentProfileId = MutableLiveData<Long>()
    val currentProfileId: LiveData<Long> = _currentProfileId

    private val _currentCartId = MutableLiveData<Long>()
    val currentCartId: LiveData<Long> = _currentCartId

    val allProfiles: LiveData<List<Profile>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = AppRepository(db)
        preferencesManager = PreferencesManager(application)
        allProfiles = repository.getAllProfiles()

        val savedProfileId = preferencesManager.currentProfileId
        if (savedProfileId != -1L) {
            _currentProfileId.value = savedProfileId
        }
    }

    fun setCurrentProfile(profileId: Long) {
        _currentProfileId.value = profileId
        preferencesManager.currentProfileId = profileId
    }

    fun setCurrentCart(cartId: Long) {
        _currentCartId.value = cartId
    }

    fun getActiveCartsByProfile(profileId: Long) = repository.getActiveCartsByProfile(profileId)
    fun getFinishedCartsByProfile(profileId: Long) = repository.getFinishedCartsByProfile(profileId)
    fun getProductsByCart(cartId: Long) = repository.getProductsByCart(cartId)

    fun insertProfile(profile: Profile, onResult: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = repository.insertProfile(profile)
            onResult(id)
        }
    }

    fun deleteProfile(profile: Profile) {
        viewModelScope.launch {
            if (_currentProfileId.value == profile.id) {
                _currentProfileId.value = -1L
                preferencesManager.clearCurrentProfile()
            }
            repository.deleteProfile(profile)
        }
    }

    fun insertCart(cart: Cart, onResult: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = repository.insertCart(cart)
            onResult(id)
        }
    }

    fun updateCart(cart: Cart) {
        viewModelScope.launch { repository.updateCart(cart) }
    }

    fun deleteCart(cart: Cart) {
        viewModelScope.launch { repository.deleteCart(cart) }
    }

    fun finishCart(cart: Cart) {
        viewModelScope.launch {
            repository.updateCart(
                cart.copy(
                    isFinished = true,
                    finishedAt = System.currentTimeMillis()
                )
            )
        }
    }

    fun insertProduct(product: Product, onResult: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = repository.insertProduct(product)
            onResult(id)
        }
    }

    fun updateProduct(product: Product) {
        viewModelScope.launch { repository.updateProduct(product) }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch { repository.deleteProduct(product) }
    }
}
