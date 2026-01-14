package com.example.renderinglist.network

import android.util.Log
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitInstance {

    init {
        Log.d("VM_TEST", "RetrofitInstance INIT called")
    }
    private const val BASE_URL = "https://dummyjson.com/"

    private val client: OkHttpClient = OkHttpClient.Builder() //object insatntiantion
                .connectTimeout(50, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

    val api: ApiService = Retrofit.Builder() //single retrofit instance
            .baseUrl(BASE_URL)
            .client(client) // ⭐ IMPORTANT
            .addConverterFactory(GsonConverterFactory.create()) //JSON → Kotlin object conversion
            .build()
            .create(ApiService::class.java)
    }


//application
//activity on create
//view model
//client
//api