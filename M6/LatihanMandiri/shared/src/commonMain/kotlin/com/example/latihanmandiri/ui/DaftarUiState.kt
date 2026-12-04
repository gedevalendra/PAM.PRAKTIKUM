package com.example.latihanmandiri.ui

import com.example.latihanmandiri.data.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data object Kosong : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
