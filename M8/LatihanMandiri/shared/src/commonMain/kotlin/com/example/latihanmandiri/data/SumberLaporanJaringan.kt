package com.example.latihanmandiri.data

import com.example.latihanmandiri.data.model.LaporanBaruDto
import com.example.latihanmandiri.data.model.keLaporan
import com.example.latihanmandiri.data.network.LaporanApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(
    private val api: LaporanApi
) : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> =
        api.semua().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        api.ambil(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow {
        emit(ambil(id))
    }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(
            LaporanBaruDto(
                judul = baru.judul,
                lokasi = baru.lokasi
            )
        ).keLaporan()
}
