package io.github.fashionparty.demostore.ui.common

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

fun formatPrice(priceInCents: Long): String {
    val amount: BigDecimal = BigDecimal.valueOf(priceInCents, 2)
    val formatter: NumberFormat = NumberFormat.getCurrencyInstance(Locale.US)
    return formatter.format(amount)
}
