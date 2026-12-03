package com.example.minggu4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import data.PenyimpananLaporan
import ui.FormLaporanScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        var diForm by rememberSaveable { mutableStateOf(false) }
        val daftar by PenyimpananLaporan.daftar.collectAsState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = { diForm = !diForm }) {
                Text(
                    if (diForm) "Lihat Daftar (${daftar.size})" else "Buat Laporan Baru"
                )
            }

            if (diForm) {
                FormLaporanScreen()
            } else {
                Text(
                    text = "Daftar Laporan",
                    style = MaterialTheme.typography.titleLarge
                )

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(daftar) { laporan ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = laporan.judul,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(text = "Lokasi: ${laporan.lokasi}")
                                Text(text = "Prioritas: ${laporan.prioritas}")
                            }
                        }
                    }
                }
            }
        }
    }
}
