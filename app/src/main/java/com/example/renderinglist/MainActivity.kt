package com.example.renderinglist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.renderinglist.model.ProductItem
import com.example.renderinglist.viewmodel.ProductViewModel


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("VM_TEST", "for activity  ")
        setContent {
            androidx.compose.material3.MaterialTheme {
                androidx.compose.material3.Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val viewModel: ProductViewModel = viewModel()
                    ProductListScreen(viewModel.productList,viewModel.isLoading)
                }
            }
        }
    }
}


@Composable
fun ProductListScreen(products: List<ProductItem>,
                      isLoading: Boolean) {

    when {
        isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        products.isEmpty() -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No products found")
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(
                    items = products,
                    key = { it.id }//index baased identity
                ) { product ->
                    ProductItemUI(product)
                }
            }

        }
    }
}



@Composable
fun ProductItemUI(product: ProductItem) {

    val imageUrl = remember { product.thumbnail }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current) //Image ko load karne ka pura instruction
                .data(product.thumbnail) //Actual image ka source
                .crossfade(true)//image load hone par smooth fade animation
                .size(128) //  limit decode size
                .build(),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
        )


        Spacer(modifier = Modifier.width(12.dp))

        Column {

            Text(
                text = product.title,
                fontWeight = FontWeight.Bold
            )

            Text(text = "₹ %.2f".format(product.price))

            Text(text = "⭐ ${product.rating}")
        }
    }
}

