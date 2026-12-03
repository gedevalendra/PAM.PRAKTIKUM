package com.example.m2.coroutine

import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val waktuBerurutan = ukurBerurutan(7)
    println("Waktu berurutan : ${waktuBerurutan.inWholeMilliseconds} ms")

    val waktuBersamaan = ukurBersamaan(7)
    println("Waktu bersamaan          : ${waktuBersamaan.inWholeMilliseconds} ms")

    val waktuSatuBaris = ukurAsyncAwaitSatuBaris(7)
    println("Waktu async.await 1 baris: ${waktuSatuBaris.inWholeMilliseconds} ms")

    val detail = muatDetail(7)
    println("[muatDetail IO] ${detail.laporan.judul} | riwayat: ${detail.riwayat}")
}
