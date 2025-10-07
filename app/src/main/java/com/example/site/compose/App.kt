package com.example.site.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("site-clockin-ui", "engine ready=$ok ($message)") }
    }
}
