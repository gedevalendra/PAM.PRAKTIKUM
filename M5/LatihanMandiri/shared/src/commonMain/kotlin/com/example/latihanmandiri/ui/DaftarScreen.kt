package com.example.latihanmandiri.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    ujiStringRouteError: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Daftar Laporan",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { bukaDetail(7) }
        ) {
            Text("Lihat Detail Laporan 7")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { bukaDetail(99) }
        ) {
            Text("Uji Detail ID 99 (Tidak Ada)")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = bukaForm
        ) {
            Text("Buat Laporan")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = ujiStringRouteError
        ) {
            Text("Uji Rute String (detail/abc)")
        }
    }
}
