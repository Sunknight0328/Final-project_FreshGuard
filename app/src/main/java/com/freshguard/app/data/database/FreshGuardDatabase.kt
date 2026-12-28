package com.freshguard.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.freshguard.app.data.dao.IngredientDao
import com.freshguard.app.data.model.Ingredient

/**
 * Room Database
 * Singleton pattern, provides database instance
 */
@Database(
    entities = [Ingredient::class],
    version = 1,
    exportSchema = false
)
abstract class FreshGuardDatabase : RoomDatabase() {

    abstract fun ingredientDao(): IngredientDao

    companion object {
        @Volatile
        private var INSTANCE: FreshGuardDatabase? = null

        fun getDatabase(context: Context): FreshGuardDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FreshGuardDatabase::class.java,
                    "freshguard_database"
                )
                    .fallbackToDestructiveMigration() // For development only, provide Migration for production
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
