package io.github.fashionparty.demostore.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.fashionparty.demostore.R
import io.github.fashionparty.demostore.domain.model.Product
import io.github.fashionparty.demostore.ui.theme.DemoStoreTheme

@Composable
fun ProductListScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductListViewModel = viewModel()
) {
    val uiState: ProductListUiState = viewModel.uiState.collectAsStateWithLifecycle().value

    ProductListContent(
        uiState = uiState,
        modifier = modifier
    )
}

@Composable
private fun ProductListContent(
    uiState: ProductListUiState,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name))
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = uiState.products,
                key = { product -> product.id }
            ) { product ->
                ProductCard(product = product)
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductListContentPreview() {
    DemoStoreTheme {
        ProductListContent(
            uiState = ProductListUiState(
                products = listOf(
                    Product(id = 1, name = "Wireless headphones", priceInCents = 4999, rating = 4.56),
                    Product(id = 2, name = "Bamboo cutting board", priceInCents = 1499, rating = 4.12)
                )
            )
        )
    }
}
