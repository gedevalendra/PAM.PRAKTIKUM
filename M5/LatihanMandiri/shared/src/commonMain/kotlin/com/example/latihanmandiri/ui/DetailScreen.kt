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
fun LayarDetail(
    id: Int,
    kembali: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Detail Laporan",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "ID Laporan: $id"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = kembali) {
            Text("Kembali")
        }
    }
}
