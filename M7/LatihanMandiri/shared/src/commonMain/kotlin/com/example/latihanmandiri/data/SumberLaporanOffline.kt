package com.example.latihanmandiri.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.example.latihanmandiri.data.model.LaporanBaruDto
import com.example.latihanmandiri.data.model.keLaporan
import com.example.latihanmandiri.data.network.LaporanApi
import com.example.latihanmandiri.db.LaporKampusDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import com.example.latihanmandiri.db.Laporan as LaporanRow

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) : Sumber<Laporan> {

    private val queries = db.laporanQueries
    private val drafQueries = db.drafQueries

    fun ambilDraf(): Pair<String, String>? =
        drafQueries.ambil().executeAsOneOrNull()?.let { it.judul to it.lokasi }

    fun simpanDraf(judul: String, lokasi: String) {
        drafQueries.simpan(judul = judul, lokasi = lokasi)
    }

    fun hapusDraf() {
        drafQueries.hapus()
    }

    fun pantauSemua(): Flow<List<Laporan>> =
        queries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { rows -> rows.map { it.keModel() } }

    suspend fun segarkan() {
        // 1. Ambil data terbaru dari server terlebih dahulu
        val terbaru = api.semua().map { it.keLaporan() }

        // 2. Setelah sukses, ganti isi tabel lokal secara atomik dalam transaksi
        db.transaction {
            queries.hapusSemua()
            terbaru.forEachIndexed { index, item ->
                queries.simpan(
                    id = item.id.toLong(),
                    judul = item.judul,
                    lokasi = item.lokasi,
                    status = item.status,
                    petugas = null,
                    catatan = null,
                    diperbaruiPada = index.toLong()
                )
            }
        }
    }

    override suspend fun semua(): List<Laporan> =
        queries.semua().executeAsList().map { it.keModel() }

    override suspend fun ambil(id: Int): Laporan =
        queries.byId(id.toLong()).executeAsOneOrNull()?.keModel()
            ?: api.ambil(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> =
        queries.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .filterNotNull()
            .map { it.keModel() }

    override suspend fun kirim(baru: Laporan): Laporan {
        val hasil = api.kirim(
            LaporanBaruDto(
                judul = baru.judul,
                lokasi = baru.lokasi
            )
        ).keLaporan()

        queries.simpan(
            id = hasil.id.toLong(),
            judul = hasil.judul,
            lokasi = hasil.lokasi,
            status = hasil.status,
            petugas = null,
            catatan = null,
            diperbaruiPada = 0L
        )
        return hasil
    }
}

private fun LaporanRow.keModel(): Laporan = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    status = status
)
