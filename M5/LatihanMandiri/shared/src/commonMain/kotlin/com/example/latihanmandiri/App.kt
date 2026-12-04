package com.example.latihanmandiri

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.latihanmandiri.ui.FormLaporanScreen
import com.example.latihanmandiri.ui.LayarDaftar
import com.example.latihanmandiri.ui.LayarDetail

@Composable
@Preview
fun App() {
    MaterialTheme {
        Box(modifier = Modifier.safeContentPadding()) {
            LaporKampusApp()
        }
    }
}

@Composable
fun LaporKampusApp() {
    var layar by remember { mutableStateOf("daftar") }
    var detailId by remember { mutableStateOf(0) }

    when (layar) {
        "daftar" -> LayarDaftar(
            bukaDetail = { id ->
                detailId = id
                layar = "detail"
            },
            bukaForm = { layar = "form" }
        )

        "detail" -> LayarDetail(
            id = detailId,
            kembali = { layar = "daftar" }
        )

        "form" -> FormLaporanScreen(
            selesai = { layar = "daftar" }
        )
    }
}
