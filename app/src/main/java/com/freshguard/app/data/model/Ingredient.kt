package com.freshguard.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


/**
 * Ingredient entity class
 * Room database entity for local storage
 */
@Entity(tableName = "ingredients")
data class Ingredient(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String,
    val expiryDate: Long, // Stored as timestamp
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false, // Whether synced to cloud (reserved for Firestore interface)
    val imagePath: String? = null // Image path (reserved for OCR interface)
) {
    /**
     * Check if ingredient is expiring soon (within 3 days)
     */
    fun isExpiringSoon(currentTime: Long = System.currentTimeMillis()): Boolean {
        val threeDaysInMillis = 3 * 24 * 60 * 60 * 1000L
        return expiryDate - currentTime <= threeDaysInMillis && expiryDate >= currentTime
    }

    /**
     * Check if ingredient is expired
     */
    fun isExpired(now: Long = System.currentTimeMillis()): Boolean {
        return expiryDate < now
    }

    /**
     * Get remaining days until expiry
     */
    fun getDaysUntilExpiry(): Long {
        val diff = expiryDate - System.currentTimeMillis()
        return if (diff > 0) diff / (24 * 60 * 60 * 1000) else 0
    }
}
