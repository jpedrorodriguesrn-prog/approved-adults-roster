package com.example.school.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("approved-adults-roster", "engine ready=$ok ($message)") }
    }
}
