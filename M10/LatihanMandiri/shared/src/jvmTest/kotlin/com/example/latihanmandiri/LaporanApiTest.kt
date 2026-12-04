package com.example.latihanmandiri

import com.example.latihanmandiri.data.model.LaporanBaruDto
import com.example.latihanmandiri.data.network.LaporanApi
import com.example.latihanmandiri.data.network.buatClient
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LaporanApiTest {

    @Test
    fun ujiGetSemuaGetSatuDanPost() = runBlocking {
        val client = buatClient()
        try {
            val api = LaporanApi(client)

            val semua = api.semua()
            println("GET semua -> jumlah: ${semua.size}, pertama: ${semua.first().judul}")
            assertTrue(semua.isNotEmpty())

            val satu = api.ambil(1)
            println("GET satu (1) -> id=${satu.id}, judul=${satu.judul}")
            assertEquals(1, satu.id)

            val terkirim = api.kirim(LaporanBaruDto(judul = "AC rusak", lokasi = "GKU 1 R201"))
            println("POST baru -> id=${terkirim.id}, judul=${terkirim.judul}, lokasi=${terkirim.lokasi}")
            assertEquals("AC rusak", terkirim.judul)
        } finally {
            client.close()
        }
    }
}
