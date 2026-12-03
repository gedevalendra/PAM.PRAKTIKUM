package ui

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    require(kali >= 0) { "Jumlah pengulangan tidak boleh negatif: $kali" }
    for (indeks in 0 until kali) {
        aksi(indeks)
    }
}

fun demoUlangi(): List<String> {
    val hasil = mutableListOf<String>()
    ulangi(5) { i ->
        hasil.add("Laporan ke-${i + 1}")
    }
    return hasil
}
