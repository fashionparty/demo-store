package io.github.fashionparty.demostore.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import io.github.fashionparty.demostore.ui.theme.DemoStoreTheme

@Composable
fun MessageContent(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onActionClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = description,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
        if (actionLabel != null) {
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onActionClick) {
                Text(text = actionLabel)
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun MessageContentEmptyPreview() {
    DemoStoreTheme {
        Surface {
            MessageContent(
                title = "No favorites yet",
                description = "Products you like will appear here.",
                modifier = Modifier.height(240.dp)
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun MessageContentErrorPreview() {
    DemoStoreTheme {
        Surface {
            MessageContent(
                title = "No internet connection",
                description = "Check your connection and try again.",
                modifier = Modifier.height(240.dp),
                actionLabel = "Try again"
            )
        }
    }
}
