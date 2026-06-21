package com.example.supermarketapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val avatarResName: String = "gato1",
    val createdAt: Long = System.currentTimeMillis()
)