package com.example.latihanmandiri

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.latihanmandiri.data.local.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LatihanMandiri",
    ) {
        App(driverFactory = DriverFactory())
    }
}
