package com.example.latihanmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihanmandiri.components.LabelStatus
import com.example.latihanmandiri.viewmodel.DetailUiState

@Composable
fun LayarDetail(
    state: DetailUiState,
    ubahStatus: (String) -> Unit,
    kembali: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = kembali) {
            Text("Kembali")
        }

        when (state) {
            DetailUiState.Memuat -> {
                CircularProgressIndicator()
            }

            DetailUiState.TidakDitemukan -> {
                Text("Laporan tidak ditemukan")
            }

            is DetailUiState.Ada -> {
                Text(
                    text = state.laporan.judul,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = state.laporan.lokasi)
                LabelStatus(status = state.laporan.status)

                Spacer(modifier = Modifier.height(8.dp))

                val statusBerikutnya = if (state.laporan.status == "Selesai") {
                    "Diproses"
                } else {
                    "Selesai"
                }

                Button(onClick = { ubahStatus(statusBerikutnya) }) {
                    Text("Ubah Status ke $statusBerikutnya")
                }
            }
        }
    }
}
