package co.finflux.microfinance.empower.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.AsyncImage
import coil3.compose.setSingletonImageLoaderFactory
import coil3.fetch.NetworkFetcher

@Composable
fun NetworkImage(modifier: Modifier = Modifier, imageUrl: String, contentDescription: String? = null) {
    AsyncImage(modifier = modifier, model = imageUrl, contentDescription = contentDescription)
}

@OptIn(ExperimentalCoilApi::class)
@Composable
fun setupNetworkImage() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(NetworkFetcher.Factory())
            }
            .build()
    }
}