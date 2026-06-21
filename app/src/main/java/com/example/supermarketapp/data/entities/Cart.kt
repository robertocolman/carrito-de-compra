package com.example.supermarketapp.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "carts",
    foreignKeys = [ForeignKey(
        entity = Profile::class,
        parentColumns = ["id"],
        childColumns = ["profileId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class Cart(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val profileId: Long,
    val supermarket: String,
    val name: String,
    val createdAt: Long = System.currentTimeMillis(),
    val finishedAt: Long? = null,
    val isFinished: Boolean = false
)
