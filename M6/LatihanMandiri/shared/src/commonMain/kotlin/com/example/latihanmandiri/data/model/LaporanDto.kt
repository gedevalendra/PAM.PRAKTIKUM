package com.example.latihanmandiri.data.model

import com.example.latihanmandiri.data.Laporan
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * DTO yang dicocokkan dengan JSON dari https://jsonplaceholder.typicode.com/posts
 * Contoh JSON server:
 * {
 *   "userId": 1,
 *   "id": 1,
 *   "title": "sunt aut facere...",
 *   "body": "quia et suscipit..."
 * }
 * Catatan: field "userId" sengaja tidak dimasukkan agar dapat menguji ignoreUnknownKeys.
 */
@Serializable
data class LaporanDto(
    val id: Int,
    @SerialName("title") val judul: String,
    @SerialName("body") val lokasi: String,
    val status: String = "Diproses",
    val petugas: String? = null,
    val catatan: String? = null
)

@Serializable
data class LaporanBaruDto(
    @SerialName("title") val judul: String,
    @SerialName("body") val lokasi: String
)

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    status = when (status) {
        "Diproses" -> if (petugas.isNullOrBlank()) "Diproses" else "Diproses ($petugas)"
        "Selesai" -> if (catatan.isNullOrBlank()) "Selesai" else "Selesai ($catatan)"
        else -> "Baru"
    }
)
