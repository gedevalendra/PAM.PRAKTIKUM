package com.example.latihanmandiri

import com.example.latihanmandiri.data.local.DriverFactory
import com.example.latihanmandiri.db.LaporKampusDb
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanDbTest {

    @Test
    fun ujiSimpanDuaKaliDanExecuteAsList() {
        val driver = DriverFactory().createDriver()
        try {
            val db = LaporKampusDb(driver)
            val queries = db.laporanQueries

            queries.simpan(
                id = 1L,
                judul = "AC mati",
                lokasi = "GKU 1 R201",
                status = "Diproses",
                petugas = "Pak Joko",
                catatan = null,
                diperbaruiPada = 1733290000L
            )

            queries.simpan(
                id = 2L,
                judul = "Lampu kelas rusak",
                lokasi = "Gedung E R105",
                status = "Baru",
                petugas = null,
                catatan = "Berkedip sejak pagi",
                diperbaruiPada = 1733290100L
            )

            val hasil = queries.semua().executeAsList()
            hasil.forEach { println(it) }

            assertEquals(2, hasil.size)
            assertEquals("Lampu kelas rusak", hasil[0].judul)
            assertEquals("AC mati", hasil[1].judul)
        } finally {
            driver.close()
        }
    }
}
