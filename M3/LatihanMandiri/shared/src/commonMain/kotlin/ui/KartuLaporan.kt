package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: (() -> Unit)? = null
) {
    val konten: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (ringkas) 10.dp else 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = laporan.judul,
                    fontWeight = FontWeight.Bold
                )
                if (!ringkas) {
                    Text(
                        text = laporan.lokasi,
                        color = Color.Gray
                    )
                }
            }
            LabelStatus(laporan.status)
        }
    }

    if (onKlik != null) {
        Card(
            onClick = onKlik,
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            konten()
        }
    } else {
        Card(
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            konten()
        }
    }
}

@Composable
fun DemoKartuLaporan(semua: List<Laporan> = contohLaporan) {
    var pesanKlik by remember { mutableStateOf("Belum ada kartu diklik") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "1. Kartu Biasa",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        KartuLaporan(semua[0])

        Text(
            text = "2. Kartu Ringkas (ringkas = true)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        KartuLaporan(semua[1], ringkas = true)

        Text(
            text = "3. Kartu Interaktif (onKlik)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        KartuLaporan(
            laporan = semua[2],
            onKlik = {
                pesanKlik = "Dipilih #${semua[2].id}: ${semua[2].judul}"
            }
        )

        Text(
            text = pesanKlik,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
