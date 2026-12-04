package com.example.latihanmandiri.utils

fun artiStatus(kode: Int): String =
    when (kode / 100) {
        2 -> "berhasil"
        3 -> "pengalihan"
        4 -> "permintaan kita keliru"
        5 -> "server bermasalah"
        else -> "lainnya"
    }

fun requestBerhasil(kode: Int): Boolean {
    return kode in 200..299
}
