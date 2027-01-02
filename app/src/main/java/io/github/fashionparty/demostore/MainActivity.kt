package io.github.fashionparty.demostore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.fashionparty.demostore.ui.catalog.ProductListScreen
import io.github.fashionparty.demostore.ui.theme.DemoStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoStoreTheme {
                ProductListScreen()
            }
        }
    }
}
