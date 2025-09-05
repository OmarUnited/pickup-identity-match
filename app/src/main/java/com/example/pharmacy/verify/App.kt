package com.example.pharmacy.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("pickup-identity-match", "engine ready=$ok ($message)") }
    }
}
