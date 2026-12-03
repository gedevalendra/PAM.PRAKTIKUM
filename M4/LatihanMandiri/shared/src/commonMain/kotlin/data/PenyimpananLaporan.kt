package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Laporan(
    val judul: String,
    val lokasi: String,
    val prioritas: Int = 3
)

object PenyimpananLaporan {
    private val contoh = listOf(
        Laporan(judul = "AC mati", lokasi = "GKU 2 R305", prioritas = 3),
        Laporan(judul = "Lampu berkedip", lokasi = "Lab Komputer 1", prioritas = 2)
    )

    private val _daftar = MutableStateFlow(contoh)
    val daftar = _daftar.asStateFlow()

    fun tambah(laporan: Laporan) {
        _daftar.update { listOf(laporan) + it }
    }
}
