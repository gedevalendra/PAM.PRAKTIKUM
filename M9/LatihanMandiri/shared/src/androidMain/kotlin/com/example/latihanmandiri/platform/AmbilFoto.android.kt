package com.example.latihanmandiri.platform

import android.graphics.Bitmap
import androidx.compose.runtime.Composable
import com.example.latihanmandiri.ui.TombolFoto
import java.io.ByteArrayOutputStream

@Composable
actual fun TombolAmbilFoto(
    onFoto: (ByteArray?) -> Unit
) {
    TombolFoto(
        onFoto = { bitmap ->
            onFoto(
                bitmap?.let { b ->
                    val keluar = ByteArrayOutputStream()
                    b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
                    keluar.toByteArray()
                }
            )
        }
    )
}
