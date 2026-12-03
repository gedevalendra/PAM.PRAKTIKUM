package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun ContohKomponen(laporan: Laporan) {
    Column {
        Text(
            text = laporan.judul,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Button(onClick = { }) {
            Text("Kirim laporan")
        }

        OutlinedButton(onClick = { }) {
            Text("Simpan draf")
        }

        TextButton(onClick = { }) {
            Text("Batal")
        }

        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = "Prioritas tinggi",
            tint = Color(0xFF8C1515)
        )
    }
}
