package com.example.minggu4

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
