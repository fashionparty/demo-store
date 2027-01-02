package io.github.fashionparty.demostore.domain.model

data class Product(
    val id: Int,
    val name: String,
    val priceInCents: Long,
    val rating: Double
)
