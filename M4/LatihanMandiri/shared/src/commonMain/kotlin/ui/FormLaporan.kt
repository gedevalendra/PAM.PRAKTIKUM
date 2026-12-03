package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {
    // State untuk judul
    var judul by rememberSaveable { mutableStateOf("") }

    // State untuk lokasi
    var lokasi by rememberSaveable { mutableStateOf("") }

    Column {
        // Input judul
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )

        // Jumlah karakter judul
        Text("${judul.length} dari 40 karakter")

        // Input lokasi
        TextField(
            value = lokasi,
            onValueChange = { lokasi = it },
            label = { Text("Lokasi") }
        )
    }
}
