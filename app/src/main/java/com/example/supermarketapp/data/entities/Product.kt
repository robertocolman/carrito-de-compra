package com.example.supermarketapp.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "products",
    foreignKeys = [ForeignKey(
        entity = Cart::class,
        parentColumns = ["id"],
        childColumns = ["cartId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val cartId: Long,
    val name: String,
    val status: ProductStatus = ProductStatus.PENDING,
    val price: Double? = null
)

enum class ProductStatus {
    PENDING,    // No marcado
    FOUND,      // Tilde - encontrado
    NOT_FOUND   // X - no había
}
