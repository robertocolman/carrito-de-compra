package com.example.supermarketapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.supermarketapp.data.entities.Cart

@Dao
interface CartDao {
    @Query("SELECT * FROM carts WHERE profileId = :profileId AND isFinished = 0 ORDER BY createdAt DESC")
    fun getActiveCartsByProfile(profileId: Long): LiveData<List<Cart>>

    @Query("SELECT * FROM carts WHERE profileId = :profileId AND isFinished = 1 ORDER BY finishedAt DESC")
    fun getFinishedCartsByProfile(profileId: Long): LiveData<List<Cart>>

    @Query("SELECT * FROM carts WHERE id = :cartId")
    suspend fun getCartById(cartId: Long): Cart?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCart(cart: Cart): Long

    @Update
    suspend fun updateCart(cart: Cart)

    @Delete
    suspend fun deleteCart(cart: Cart)
}
