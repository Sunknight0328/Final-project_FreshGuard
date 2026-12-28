package com.freshguard.app

import com.freshguard.app.data.model.Ingredient
import org.junit.Assert.*
import org.junit.Test

class IngredientTest {
    private val now = 1_800_000_000_000L
    private fun food(offset: Long) = Ingredient(name = "Milk", category = "Dairy", expiryDate = now + offset)

    @Test fun expiredItemsAreExcluded() {
        assertTrue(food(-1).isExpired(now))
        assertFalse(food(-1).isExpiringSoon(now))
    }

    @Test fun includesBothEndpoints() {
        assertFalse(food(0).isExpired(now))
        assertTrue(food(0).isExpiringSoon(now))
        assertTrue(food(72 * 3600000L).isExpiringSoon(now))
        assertFalse(food(72 * 3600000L + 1).isExpiringSoon(now))
    }
}
