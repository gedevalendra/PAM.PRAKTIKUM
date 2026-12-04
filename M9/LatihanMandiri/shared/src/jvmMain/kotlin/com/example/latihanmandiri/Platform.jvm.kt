package com.example.latihanmandiri

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun vibrate() {
    // Tidak ada getaran pada Desktop
}
