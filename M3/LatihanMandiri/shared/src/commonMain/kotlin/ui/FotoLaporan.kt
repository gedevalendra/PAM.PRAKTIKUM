package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun LabelStatus(
    status: String,
    modifier: Modifier = Modifier,
    warnaLatar: Color = Color(0xFF8C1515)
) {
    Box(
        modifier = modifier
            .background(
                color = warnaLatar,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = status,
            color = Color.White,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun LabelStatus(
    status: StatusLaporan,
    modifier: Modifier = Modifier
) {
    val warna = when (status) {
        StatusLaporan.Baru -> Color(0xFF8C1515)
        StatusLaporan.Diproses -> Color(0xFFE65100)
        StatusLaporan.Selesai -> Color(0xFF2E7D32)
    }
    LabelStatus(
        status = status.label,
        modifier = modifier,
        warnaLatar = warna
    )
}

@Composable
fun FotoLaporan(
    status: String = "Prioritas Tinggi",
    tukarUrutan: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        if (!tukarUrutan) {
            // Anak pertama: Foto (di bawah)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFCFD8DC)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Foto Laporan",
                    color = Color(0xFF37474F),
                    fontWeight = FontWeight.SemiBold
                )
            }
            // Anak kedua: LabelStatus (di atas foto -> terlihat)
            LabelStatus(
                status = status,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            )
        } else {
            // Urutan ditukar! Anak pertama: LabelStatus (di bawah -> tertutup foto)
            LabelStatus(
                status = status,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            )
            // Anak kedua: Foto (digambar paling atas -> menimpa LabelStatus)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFCFD8DC)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Foto Laporan (menimpa LabelStatus)",
                    color = Color(0xFF37474F),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun DemoFotoLaporan() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "1. Urutan Normal (Foto -> LabelStatus)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        FotoLaporan(status = "Prioritas Tinggi", tukarUrutan = false)

        Text(
            text = "2. Urutan Ditukar (LabelStatus -> Foto)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        FotoLaporan(status = "Prioritas Tinggi", tukarUrutan = true)
    }
}
