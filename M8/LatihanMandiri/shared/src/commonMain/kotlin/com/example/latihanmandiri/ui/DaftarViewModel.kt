package com.example.latihanmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.latihanmandiri.data.Laporan
import com.example.latihanmandiri.data.Sumber
import com.example.latihanmandiri.data.SumberLaporanOffline
import com.example.latihanmandiri.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        if (sumber is SumberLaporanOffline) {
            viewModelScope.launch {
                sumber.pantauSemua().collect { daftarLokal ->
                    if (daftarLokal.isNotEmpty()) {
                        _uiState.value = DaftarUiState.Berhasil(daftarLokal)
                    }
                }
            }
        }
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            if (_uiState.value !is DaftarUiState.Berhasil) {
                _uiState.value = DaftarUiState.Memuat
            }

            try {
                if (sumber is SumberLaporanOffline) {
                    sumber.segarkan()
                    val lokal = sumber.semua()
                    if (lokal.isEmpty()) {
                        _uiState.value = DaftarUiState.Kosong
                    }
                } else {
                    val hasil = sumber.semua()
                    _uiState.value = if (hasil.isEmpty()) {
                        DaftarUiState.Kosong
                    } else {
                        DaftarUiState.Berhasil(hasil)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Jika sudah ada data lokal tersimpan, pertahankan tampilan daftar terakhir
                if (_uiState.value !is DaftarUiState.Berhasil) {
                    _uiState.value = DaftarUiState.Gagal(pesanUntuk(e))
                }
            }
        }
    }
}
