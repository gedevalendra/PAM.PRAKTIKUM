package com.example.latihanmandiri.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.latihanmandiri.data.SumberUji
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {

    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(
                vm = FormLaporanViewModel(SumberUji()),
                selesai = {}
            )
        }

        // Kondisi awal: tombol Kirim belum aktif
        onNodeWithText("Kirim").assertIsNotEnabled()

        // Isi judul dan lokasi
        onNodeWithText("Judul laporan").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1 R201")

        // Tombol Kirim harus aktif
        onNodeWithText("Kirim").assertIsEnabled()
    }
}
