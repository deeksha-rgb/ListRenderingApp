package com.example.renderinglist.network

import com.example.renderinglist.model.ProductResponse
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): ProductResponse
}
//here it tells that return type wil be product response


