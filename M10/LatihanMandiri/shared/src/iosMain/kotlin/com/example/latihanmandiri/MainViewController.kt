package com.example.latihanmandiri

import androidx.compose.ui.window.ComposeUIViewController
import com.example.latihanmandiri.data.local.DriverFactory

fun MainViewController() = ComposeUIViewController {
    App(driverFactory = DriverFactory())
}
