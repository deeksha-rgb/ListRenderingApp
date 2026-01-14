package com.example.renderinglist.model

//Product.kt represents a single item coming from the API.
data class ProductItem(
    val id: Int,
    val title: String,
    val price: Double,
    val rating: Double,
    val thumbnail: String
)


//Gson mapping karta hai:
//id	ProductItem.id
//ProductResponse maps the top-level API response object.
//viewmodel mai data holding ke liye use hua
//data pasing to ui screen
//lazy column iteration
//ui rendering