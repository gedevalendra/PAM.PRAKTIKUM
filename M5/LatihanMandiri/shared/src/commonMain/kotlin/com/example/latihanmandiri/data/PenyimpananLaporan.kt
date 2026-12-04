package com.example.latihanmandiri.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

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
