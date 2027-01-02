package io.github.fashionparty.demostore.ui.catalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import io.github.fashionparty.demostore.R
import io.github.fashionparty.demostore.domain.model.Product
import io.github.fashionparty.demostore.ui.common.formatPrice
import io.github.fashionparty.demostore.ui.theme.DemoStoreTheme
import java.util.Locale

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            ProductRating(rating = product.rating)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = formatPrice(priceInCents = product.priceInCents),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
private fun ProductRating(rating: Double) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(R.drawable.ic_star),
            contentDescription = stringResource(R.string.rating),
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.tertiary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = String.format(Locale.US, "%.1f", rating),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@PreviewLightDark
@Composable
private fun ProductCardPreview() {
    DemoStoreTheme {
        Surface {
            ProductCard(
                product = Product(
                    id = 1,
                    name = "Wireless headphones",
                    priceInCents = 4999,
                    rating = 4.56
                ),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductCardLongNamePreview() {
    DemoStoreTheme {
        Surface {
            ProductCard(
                product = Product(
                    id = 2,
                    name = "Stainless steel insulated water bottle with a bamboo lid, a carrying strap " +
                        "and two spare silicone seals",
                    priceInCents = 129900,
                    rating = 3.0
                ),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
