package com.example.m2.coroutine

import com.example.m2.model.Laporan
import com.example.m2.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.measureTime

data class DetailLaporan(
    val laporan: Laporan,
    val riwayat: List<String>
)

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
    delay(800)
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

// Tugas 2: Contoh anti-pattern async { }.await() satu baris
suspend fun ukurAsyncAwaitSatuBaris(id: Int): Duration = measureTime {
    coroutineScope {
        val laporan = async { ambilLaporan(id) }.await()
        val riwayat = async { ambilRiwayat(id) }.await()
        println("[async.await 1 baris] ${laporan.judul} (${riwayat.size} riwayat)")
    }
}

// Tugas 3: muatDetail dengan withContext(Dispatchers.IO)
suspend fun muatDetail(id: Int): DetailLaporan = withContext(Dispatchers.IO) {
    val deferredLaporan = async { ambilLaporan(id) }
    val deferredRiwayat = async { ambilRiwayat(id) }
    DetailLaporan(
        laporan = deferredLaporan.await(),
        riwayat = deferredRiwayat.await()
    )
}
