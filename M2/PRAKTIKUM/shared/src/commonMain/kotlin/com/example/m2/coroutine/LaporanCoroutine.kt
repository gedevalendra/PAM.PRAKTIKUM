package com.example.m2.coroutine

import com.example.m2.model.Laporan
import com.example.m2.model.StatusLaporan
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlin.time.Duration
import kotlin.time.measureTime

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(
        id = id,
        judul = "Proyektor mati",
        lokasi = "GKU 1 R201",
        fotoUrl = null,
        status = StatusLaporan.Diproses("Pak Joko")
    )
}

suspend fun ambilRiwayat(id: Int): List<String> {
    // Diubah dari delay(800) menjadi delay(1500) sesuai Tugas 1
    delay(1500)
    return listOf(
        "Laporan #$id dibuat",
        "Laporan #$id sedang diproses oleh Pak Joko"
    )
}

suspend fun ukurBerurutan(id: Int): Duration = measureTime {
    val laporan = ambilLaporan(id)
    val riwayat = ambilRiwayat(id)
    println("[Berurutan] ${laporan.judul} (${riwayat.size} riwayat)")
}

suspend fun ukurBersamaan(id: Int): Duration = measureTime {
    coroutineScope {
        val deferredLaporan = async { ambilLaporan(id) }
        val deferredRiwayat = async { ambilRiwayat(id) }
        val laporan = deferredLaporan.await()
        val riwayat = deferredRiwayat.await()
        println("[Bersamaan] ${laporan.judul} (${riwayat.size} riwayat)")
    }
}
