package com.example.m2.flow

import com.example.m2.model.label
import com.example.m2.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    jalankanDuaKaliCollect()
    jalankanTukarFilterDanMap()

    println("=== Tugas 3: SumberLaporanPalsu.pantau ===")
    val sumber = SumberLaporanPalsu()
    sumber.pantau(7).collect { laporan ->
        println("${laporan.ringkas()} -> ${laporan.status.label()}")
    }
}
