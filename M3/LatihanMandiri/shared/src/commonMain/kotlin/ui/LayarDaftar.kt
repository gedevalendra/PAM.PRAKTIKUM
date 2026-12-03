package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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

enum class ModeArrangement(val label: String) {
    SPACED_BY("spacedBy"),
    SPACE_BETWEEN("SpaceBetween"),
    CENTER("Center")
}

@Composable
fun LayarDaftar(
    daftarLaporan: List<Laporan> = listOf(
        Laporan("Proyektor GKU 1 mati"),
        Laporan("AC Ruang Kuliah C.2.1 tidak dingin"),
        Laporan("Kursi Lab Komputer 2 rusak")
    )
) {
    var mode by remember { mutableStateOf(ModeArrangement.SPACED_BY) }

    val arrangement: Arrangement.Vertical = when (mode) {
        ModeArrangement.SPACED_BY -> Arrangement.spacedBy(12.dp)
        ModeArrangement.SPACE_BETWEEN -> Arrangement.SpaceBetween
        ModeArrangement.CENTER -> Arrangement.Center
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "LayarDaftar (${mode.label})",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ModeArrangement.entries.forEach { item ->
                if (mode == item) {
                    Button(
                        onClick = { mode = item },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = item.label, maxLines = 1)
                    }
                } else {
                    OutlinedButton(
                        onClick = { mode = item },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = item.label, maxLines = 1)
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp),
            verticalArrangement = arrangement
        ) {
            daftarLaporan.forEach { laporan ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Text(
                        text = laporan.judul,
                        modifier = Modifier.padding(16.dp),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
