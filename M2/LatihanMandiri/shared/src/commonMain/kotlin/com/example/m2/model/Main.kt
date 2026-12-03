package com.example.m2.model

fun main() {
    // Langkah 1: data class (copy, equality)
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(judul = "Proyektor mati total")
    println(a.judul)
    println(b.judul)
    println(a == Laporan(7, "Proyektor mati", "GKU 1 R201", null))

    // Langkah 2: sealed class StatusLaporan
    println(warna(a.status))
    val statusDitolak = StatusLaporan.Ditolak("Laporan duplikat")
    println(warna(statusDitolak))
    println(statusDitolak.label())

    // Langkah 3: null safety (?. dan ?:)
    val foto: String? = a.fotoUrl
    val adaFoto = foto?.isNotBlank()
    val teks = foto ?: "Belum ada foto"
    println(adaFoto)
    println(teks)
    // println(foto!!.length) // berbahaya -> NullPointerException

    // Langkah 4: extension function dan lambda
    val laporanDiproses = a.copy(id = 8, status = StatusLaporan.Diproses("Pak Joko"))
    val belum = listOf(a, laporanDiproses).filter { it.status is StatusLaporan.Baru }
    println(belum.map { it.ringkas() })
    println(laporanDiproses.status.label())

    // Tugas 3: Laporan.adaFoto() tanpa operator !!
    val laporanDenganFoto = a.copy(id = 9, fotoUrl = "https://kampus.itera.ac.id/foto/9.jpg")
    println("a.adaFoto(): ${a.adaFoto()}")
    println("laporanDenganFoto.adaFoto(): ${laporanDenganFoto.adaFoto()}")
}
