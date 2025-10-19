package com.example.gestaonapalmadaamao.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.gestaonapalmadaamao.data.model.Product

@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Query("SELECT * FROM products ORDER BY name ASC")
    fun getAllProducts(): LiveData<List<Product>>

    @Update
    suspend fun updateProduct(product: Product)
}