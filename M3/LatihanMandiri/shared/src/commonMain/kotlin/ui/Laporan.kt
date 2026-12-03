package ui

sealed interface StatusLaporan {
    val label: String

    data object Baru : StatusLaporan {
        override val label: String = "Baru"
    }

    data object Diproses : StatusLaporan {
        override val label: String = "Diproses"
    }

    data object Selesai : StatusLaporan {
        override val label: String = "Selesai"
    }
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String = "GKU 1 R201",
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru
) {
    constructor(judul: String) : this(
        id = 0,
        judul = judul
    )
}

val contohLaporan: List<Laporan> = listOf(
    Laporan(
        id = 1,
        judul = "Proyektor mati",
        lokasi = "GKU 1 R201",
        fotoUrl = "https://contoh.id/foto1.jpg",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 2,
        judul = "AC mati",
        lokasi = "GKU 2 R305",
        fotoUrl = null,
        status = StatusLaporan.Diproses
    ),
    Laporan(
        id = 3,
        judul = "Keran bocor",
        lokasi = "Perpustakaan",
        fotoUrl = "https://contoh.id/foto3.jpg",
        status = StatusLaporan.Selesai
    ),
    Laporan(
        id = 4,
        judul = "Lampu koridor redup",
        lokasi = "GKU 1 Lantai 3",
        fotoUrl = null,
        status = StatusLaporan.Baru
    )
)
