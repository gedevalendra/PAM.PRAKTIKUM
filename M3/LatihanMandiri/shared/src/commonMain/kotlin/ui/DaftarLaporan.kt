package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

fun buatLaporanBanyak(jumlah: Int = 200): List<Laporan> =
    List(jumlah) { i ->
        Laporan(
            id = i,
            judul = "Laporan ke-$i",
            lokasi = "GKU ${i % 3 + 1}",
            fotoUrl = null,
            status = when (i % 3) {
                0 -> StatusLaporan.Baru
                1 -> StatusLaporan.Diproses
                else -> StatusLaporan.Selesai
            }
        )
    }

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(
                laporan = laporan,
                onKlik = { onPilih(laporan) }
            )
        }
    }
}

@Composable
fun DaftarLaporanColumn(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { laporan ->
            KartuLaporan(
                laporan = laporan,
                onKlik = { onPilih(laporan) }
            )
        }
    }
}

@Composable
fun PerbandinganDaftar(
    semua: List<Laporan> = remember { buatLaporanBanyak(200) }
) {
    var pakaiLazy by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Perbandingan 200 Laporan: ${if (pakaiLazy) "LazyColumn" else "Column + forEach"}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (pakaiLazy) {
                    Button(
                        onClick = { pakaiLazy = true },
                        modifier = Modifier.weight(1f)
                    ) { Text("LazyColumn") }
                    OutlinedButton(
                        onClick = { pakaiLazy = false },
                        modifier = Modifier.weight(1f)
                    ) { Text("Column + forEach") }
                } else {
                    OutlinedButton(
                        onClick = { pakaiLazy = true },
                        modifier = Modifier.weight(1f)
                    ) { Text("LazyColumn") }
                    Button(
                        onClick = { pakaiLazy = false },
                        modifier = Modifier.weight(1f)
                    ) { Text("Column + forEach") }
                }
            }
        }

        if (pakaiLazy) {
            DaftarLaporan(
                semua = semua,
                onPilih = { println("Dipilih #${it.id}") }
            )
        } else {
            DaftarLaporanColumn(
                semua = semua,
                onPilih = { println("Dipilih #${it.id}") }
            )
        }
    }
}
