package ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// Compose: deklaratif

@Composable
fun Judul(laporan: Laporan) {
    Text(text = laporan.judul)
}

// data berubah? Compose memanggil ulang Judul
