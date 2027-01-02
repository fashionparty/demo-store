package io.github.fashionparty.demostore.ui.common

import org.junit.Assert.assertEquals
import org.junit.Test

class PriceFormatterTest {
    @Test
    fun formatsDollarsAndCents() {
        val result: String = formatPrice(priceInCents = 999)

        assertEquals("$9.99", result)
    }

    @Test
    fun addsLeadingZerosToSmallAmounts() {
        val result: String = formatPrice(priceInCents = 5)

        assertEquals("$0.05", result)
    }

    @Test
    fun keepsZeroCentsInRoundAmounts() {
        val result: String = formatPrice(priceInCents = 2000)

        assertEquals("$20.00", result)
    }

    @Test
    fun separatesThousands() {
        val result: String = formatPrice(priceInCents = 129900)

        assertEquals("$1,299.00", result)
    }
}
