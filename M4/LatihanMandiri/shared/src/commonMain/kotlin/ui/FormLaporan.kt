package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }

    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )

        Text("${judul.length} dari 40 karakter")

        TextField(
            value = lokasi,
            onValueChange = { lokasi = it },
            label = { Text("Lokasi") }
        )
    }
}
