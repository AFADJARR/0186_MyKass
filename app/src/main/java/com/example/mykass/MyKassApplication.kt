package com.example.mykass

import android.app.Application
import com.example.mykass.repositori.ContainerApp
import com.example.mykass.repositori.DefaultContainerApp


class MyKassApplication : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp(this)
    }
}