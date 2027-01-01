package io.github.fashionparty.demostore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.fashionparty.demostore.ui.components.MessageContent
import io.github.fashionparty.demostore.ui.theme.DemoStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MessageContent(
                        title = stringResource(R.string.app_name),
                        description = stringResource(R.string.catalog_coming_soon),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
