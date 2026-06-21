package com.example.supermarketapp.data.database

import com.example.supermarketapp.data.entities.Cart
import com.example.supermarketapp.data.entities.Product
import com.example.supermarketapp.data.entities.Profile

class AppRepository(private val database: AppDatabase) {

    // Profile
    fun getAllProfiles() = database.profileDao().getAllProfiles()
    suspend fun getProfileById(id: Long) = database.profileDao().getProfileById(id)
    suspend fun insertProfile(profile: Profile) = database.profileDao().insertProfile(profile)
    suspend fun deleteProfile(profile: Profile) = database.profileDao().deleteProfile(profile)
    suspend fun getProfileCount() = database.profileDao().getProfileCount()

    // Cart
    fun getActiveCartsByProfile(profileId: Long) = database.cartDao().getActiveCartsByProfile(profileId)
    fun getFinishedCartsByProfile(profileId: Long) = database.cartDao().getFinishedCartsByProfile(profileId)
    suspend fun getCartById(cartId: Long) = database.cartDao().getCartById(cartId)
    suspend fun insertCart(cart: Cart) = database.cartDao().insertCart(cart)
    suspend fun updateCart(cart: Cart) = database.cartDao().updateCart(cart)
    suspend fun deleteCart(cart: Cart) = database.cartDao().deleteCart(cart)

    // Product
    fun getProductsByCart(cartId: Long) = database.productDao().getProductsByCart(cartId)
    suspend fun getProductsByCartSync(cartId: Long) = database.productDao().getProductsByCartSync(cartId)
    suspend fun insertProduct(product: Product) = database.productDao().insertProduct(product)
    suspend fun updateProduct(product: Product) = database.productDao().updateProduct(product)
    suspend fun deleteProduct(product: Product) = database.productDao().deleteProduct(product)
}
