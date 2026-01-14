package com.example.renderinglist

import android.app.Application
import android.util.Log

class MyApplication : Application() {
    override fun onCreate() {
        Log.d("VM_TEST", "log for application  ")
        super.onCreate()
        // Initialization code here
    }
}
