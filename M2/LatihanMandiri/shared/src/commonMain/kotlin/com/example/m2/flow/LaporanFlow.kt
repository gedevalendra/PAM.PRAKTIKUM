package com.example.m2.flow

import com.example.m2.model.StatusLaporan
import com.example.m2.model.label
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlin.time.measureTime

fun aliranStatus(): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(500)
    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(500)
    emit(StatusLaporan.Selesai("Lampu diganti"))
}

// Tugas 1: Panggil aliran.collect { } dua kali berturut-turut, catat keluaran dan lamanya
suspend fun jalankanDuaKaliCollect() {
    val aliran = aliranStatus()

    val waktu1 = measureTime {
        aliran.collect { status ->
            println("[Collect 1] ${status.label()}")
        }
    }
    println("Lama Collect 1: ${waktu1.inWholeMilliseconds} ms")

    val waktu2 = measureTime {
        aliran.collect { status ->
            println("[Collect 2] ${status.label()}")
        }
    }
    println("Lama Collect 2: ${waktu2.inWholeMilliseconds} ms")
    println("Total lama    : ${(waktu1 + waktu2).inWholeMilliseconds} ms")
}

// Tugas 2: Urutan filter dan map ditukar (map dulu, lalu filter) dan diperbaiki
// Jika setelah .map { it.label() } tetap menulis .filter { it !is StatusLaporan.Baru },
// compiler error karena tipe `it` sudah berubah dari StatusLaporan menjadi String.
fun aliranStatusMapLaluFilter(): Flow<String> = aliranStatus()
    .map { it.label() }
    .filter { it != StatusLaporan.Baru.label() }

suspend fun jalankanTukarFilterDanMap() {
    println("=== Tugas 2: map lalu filter (sudah diperbaiki) ===")
    aliranStatusMapLaluFilter().collect { label ->
        println("[Map -> Filter] $label")
    }
}
