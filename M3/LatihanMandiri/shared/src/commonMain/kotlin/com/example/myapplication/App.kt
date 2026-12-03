package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ui.ContohKomponen
import ui.Judul
import ui.Laporan
import ui.SapaanPelapor
import ui.TombolAksi

@Composable
@Preview
fun App() {
    MaterialTheme {
        val laporan = Laporan(
            judul = "Proyektor GKU 1 mati dan tidak menampilkan gambar"
        )

        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SapaanPelapor(nama = "Rina")
            HorizontalDivider()
            Judul(laporan = laporan)
            HorizontalDivider()
            ContohKomponen(laporan = laporan)
            HorizontalDivider()
            TombolAksi()
        }
    }
}
