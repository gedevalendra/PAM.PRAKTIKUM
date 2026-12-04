package com.example.latihanmandiri.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.latihanmandiri.data.Laporan
import com.example.latihanmandiri.data.PenyimpananLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = PenyimpananLaporan.daftar
        .map { semua ->
            val laporan = semua.find { it.id == id }
            if (laporan == null) {
                DetailUiState.TidakDitemukan
            } else {
                DetailUiState.Ada(laporan)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat
        )

    fun ubahStatus(statusBaru: String) {
        PenyimpananLaporan.ubahStatus(id = id, statusBaru = statusBaru)
    }
}
