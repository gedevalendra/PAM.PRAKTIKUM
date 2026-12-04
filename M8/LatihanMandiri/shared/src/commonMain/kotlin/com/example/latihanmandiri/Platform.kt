package com.example.latihanmandiri

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

// Getar 200 ms. Hanya bergetar sungguhan di Android dan iOS.
expect fun vibrate()
