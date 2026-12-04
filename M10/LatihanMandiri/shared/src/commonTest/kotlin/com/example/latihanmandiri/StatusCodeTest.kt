package com.example.latihanmandiri

import com.example.latihanmandiri.utils.artiStatus
import kotlin.test.Test
import kotlin.test.assertEquals

class StatusCodeTest {

    @Test
    fun ujiArtiStatusDengan301() {
        val daftarKode = listOf(200, 201, 301, 404, 503)
        daftarKode.forEach { kode ->
            println("$kode -> ${artiStatus(kode)}")
        }

        assertEquals("berhasil", artiStatus(200))
        assertEquals("berhasil", artiStatus(201))
        assertEquals("pengalihan", artiStatus(301))
        assertEquals("permintaan kita keliru", artiStatus(404))
        assertEquals("server bermasalah", artiStatus(503))
    }
}
