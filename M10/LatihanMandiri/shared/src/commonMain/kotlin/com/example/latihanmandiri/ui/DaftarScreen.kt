package com.example.latihanmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihanmandiri.components.KartuLaporan
import com.example.latihanmandiri.components.SapaanPelapor
import com.example.latihanmandiri.data.Laporan
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DaftarScreen(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    vm: DaftarViewModel = koinViewModel()
) {
    val state by vm.uiState.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val s = state) {
            DaftarUiState.Memuat -> CircularProgressIndicator()

            DaftarUiState.Kosong -> Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Belum ada laporan")
                Button(onClick = bukaForm) {
                    Text("Buat Laporan")
                }
            }

            is DaftarUiState.Berhasil -> LayarDaftar(
                daftar = s.laporan,
                bukaDetail = bukaDetail,
                bukaForm = bukaForm,
                muatUlang = vm::muat
            )

            is DaftarUiState.Gagal -> PesanGagal(
                pesan = s.pesan,
                onCobaLagi = vm::muat
            )
        }
    }
}

@Composable
fun PesanGagal(
    pesan: String,
    onCobaLagi: () -> Unit
) {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = pesan)
        Button(onClick = onCobaLagi) {
            Text("Coba lagi")
        }
    }
}

@Composable
fun LayarDaftar(
    daftar: List<Laporan>,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    muatUlang: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SapaanPelapor(nama = "Pelapor")

        Text(
            text = "Daftar Laporan",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = bukaForm) {
            Text("Buat Laporan")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(daftar, key = { it.id }) { laporan ->
                KartuLaporan(
                    laporan = laporan,
                    onClick = { bukaDetail(laporan.id) }
                )
            }
        }
    }
}
