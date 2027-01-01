package io.github.fashionparty.demostore.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp

@Composable
fun DemoStoreTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

@PreviewLightDark
@Composable
private fun DemoStoreThemePreview() {
    DemoStoreTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Product name",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "Product description",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = {}) {
                    Text(text = "Add to cart")
                }
                FilledTonalButton(onClick = {}) {
                    Text(text = "Add to favorites")
                }
            }
        }
    }
}
