package com.example.supermarketapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.supermarketapp.data.entities.Product

@Dao
interface ProductDao {
    @Query("SELECT * FROM products WHERE cartId = :cartId ORDER BY id ASC")
    fun getProductsByCart(cartId: Long): LiveData<List<Product>>

    @Query("SELECT * FROM products WHERE cartId = :cartId ORDER BY id ASC")
    suspend fun getProductsByCartSync(cartId: Long): List<Product>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product): Long

    @Update
    suspend fun updateProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)
}
