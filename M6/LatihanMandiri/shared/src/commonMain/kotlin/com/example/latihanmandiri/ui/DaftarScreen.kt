package com.example.latihanmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihanmandiri.components.KartuLaporan
import com.example.latihanmandiri.components.SapaanPelapor
import com.example.latihanmandiri.data.PenyimpananLaporan

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()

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
