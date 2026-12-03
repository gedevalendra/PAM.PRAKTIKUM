package com.example.minggu4

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ui.FormLaporanScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        Box(modifier = Modifier.safeContentPadding()) {
            FormLaporanScreen()
        }
    }
}
