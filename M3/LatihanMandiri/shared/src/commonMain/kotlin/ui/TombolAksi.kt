package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {}
) {
    Column {
        Button(onClick = onKirim) {
            Text("Kirim laporan")
        }

        OutlinedButton(onClick = onSimpanDraf) {
            Text("Simpan draf")
        }

        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}

