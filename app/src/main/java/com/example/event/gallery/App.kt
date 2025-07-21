package com.example.event.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("event-attendee-faces", "engine ready=$ok ($message)") }
    }
}
