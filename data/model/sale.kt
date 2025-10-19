package com.example.gestaonapalmadaamao.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productId: Int,
    val quantitySold: Int,
    val totalPrice: Double,
    val saleDate: Date = Date()
)