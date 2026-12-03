package ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val galatJudul: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) {
            "Minimal 3 huruf"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = !sedangMengirim &&
            judul.trim().length >= 3 &&
            lokasi.isNotBlank()
}
