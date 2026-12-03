package com.example.m2.flow

import com.example.m2.model.Laporan
import com.example.m2.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanPalsu {
    fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = Laporan(
            id = id,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = null,
            status = StatusLaporan.Baru
        )
        emit(awal)
        delay(500)
        emit(awal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(500)
        emit(awal.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }
}
