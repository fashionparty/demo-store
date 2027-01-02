package io.github.fashionparty.demostore.ui.catalog

import androidx.lifecycle.ViewModel
import io.github.fashionparty.demostore.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProductListViewModel : ViewModel() {

    val uiState: StateFlow<ProductListUiState> = MutableStateFlow(
        ProductListUiState(products = placeholder)
    )
}

private val placeholder: List<Product> = listOf(
    Product(id = 1, name = "Wireless headphones", priceInCents = 4999, rating = 4.56),
    Product(id = 2, name = "Bamboo cutting board", priceInCents = 1499, rating = 4.12),
    Product(id = 3, name = "Running shoes", priceInCents = 8900, rating = 3.87),
    Product(id = 4, name = "Ceramic coffee mug", priceInCents = 999, rating = 4.91),
    Product(id = 5, name = "Mechanical keyboard", priceInCents = 12950, rating = 4.33),
    Product(id = 6, name = "Leather wallet", priceInCents = 3500, rating = 2.98),
    Product(id = 7, name = "Desk lamp", priceInCents = 2799, rating = 3.64),
    Product(id = 8, name = "14-inch laptop", priceInCents = 129900, rating = 4.72)
)
