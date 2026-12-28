package com.freshguard.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.freshguard.app.data.model.Ingredient

/**
 * Ingredient Data Access Object
 * Provides database CRUD operations
 */
@Dao
interface IngredientDao {

    @Query("SELECT * FROM ingredients ORDER BY expiryDate ASC")
    fun getAllIngredients(): LiveData<List<Ingredient>>

    @Query("SELECT * FROM ingredients WHERE expiryDate >= :currentTime AND expiryDate <= :threeDaysLater ORDER BY expiryDate ASC")
    fun getExpiringSoonIngredients(currentTime: Long, threeDaysLater: Long): LiveData<List<Ingredient>>

    @Query("SELECT * FROM ingredients WHERE id = :id")
    suspend fun getIngredientById(id: Long): Ingredient?

    @Query("SELECT * FROM ingredients WHERE category = :category ORDER BY expiryDate ASC")
    fun getIngredientsByCategory(category: String): LiveData<List<Ingredient>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredient(ingredient: Ingredient): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredients(ingredients: List<Ingredient>)

    @Update
    suspend fun updateIngredient(ingredient: Ingredient)

    @Delete
    suspend fun deleteIngredient(ingredient: Ingredient)

    @Query("DELETE FROM ingredients WHERE id = :id")
    suspend fun deleteIngredientById(id: Long)

    @Query("SELECT COUNT(*) FROM ingredients")
    fun getTotalCount(): LiveData<Int>

    @Query("SELECT * FROM ingredients WHERE isSynced = 0")
    suspend fun getUnsyncedIngredients(): List<Ingredient>

    @Query("UPDATE ingredients SET isSynced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Long)
}
