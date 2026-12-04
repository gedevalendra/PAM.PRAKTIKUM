package com.example.latihanmandiri.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(
        listOf(
            Laporan(
                id = 7,
                judul = "AC mati",
                lokasi = "GKU 1 R201",
                status = "Diproses"
            ),
            Laporan(
                id = 8,
                judul = "Lampu rusak",
                lokasi = "Gedung E",
                status = "Selesai"
            )
        )
    )

    val daftar = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String): Int {
        val idBaru = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        val laporanBaru = Laporan(
            id = idBaru,
            judul = judul.trim(),
            lokasi = lokasi.trim(),
            status = "Diproses"
        )
        _daftar.update { listOf(laporanBaru) + it }
        return idBaru
    }

    fun ubahStatus(id: Int, statusBaru: String) {
        _daftar.value = _daftar.value.map { laporan ->
            if (laporan.id == id) {
                laporan.copy(status = statusBaru)
            } else {
                laporan
            }
        }
    }
}
