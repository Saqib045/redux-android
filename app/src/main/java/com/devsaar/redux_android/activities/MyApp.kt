package com.devsaar.redux_android.activities

import android.app.Application
import android.content.Context
import android.view.View

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        com.devsaar.redux_android.activities.MyApp.Companion.instance = this
    }

    companion object {

        @JvmStatic
        var instance: com.devsaar.redux_android.activities.MyApp? = null
            private set

        @JvmStatic
        val context: Context
            get() = com.devsaar.redux_android.activities.MyApp.Companion.instance!!.applicationContext
    }
}