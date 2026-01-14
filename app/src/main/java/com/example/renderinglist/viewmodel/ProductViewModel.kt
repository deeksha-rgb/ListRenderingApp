package com.example.renderinglist.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.renderinglist.model.ProductItem
import com.example.renderinglist.network.RetrofitInstance
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    var productList by mutableStateOf<List<ProductItem>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        Log.d("VM_TEST", "🔥 ProductViewModel INIT called")
        fetchProducts()
    }


    private fun fetchProducts() {
        //api call through launch
        viewModelScope.launch {
            Log.d("VM_TEST", "launching scope  ")
            try {//converting the object to the list
                isLoading=true
                val response = RetrofitInstance.api.getProducts()
                productList = response.products
            } catch (e: Exception) {
                Log.e("VM_TEST", "Network error", e)
                productList = emptyList() // safe fallback
            }
            finally {
                isLoading = false //  stop loading
            }
        }
    }


}


