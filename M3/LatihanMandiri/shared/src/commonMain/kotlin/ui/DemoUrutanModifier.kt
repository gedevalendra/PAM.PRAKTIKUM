package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DemoUrutanModifier() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Pembuktian Urutan Modifier",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "padding(16.dp) -> background -> padding(8.dp)",
            style = MaterialTheme.typography.labelLarge
        )

        // Garis tepi luar hanya untuk memperlihatkan batas wadah (margin 16.dp di luar background)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.Gray)
        ) {
            Text(
                text = "Halo Compose!",
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFFBBDEFB))
                    .padding(8.dp),
                fontWeight = FontWeight.Medium
            )
        }
    }
}
