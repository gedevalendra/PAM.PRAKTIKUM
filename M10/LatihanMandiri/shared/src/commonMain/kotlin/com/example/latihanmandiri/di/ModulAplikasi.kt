package com.example.latihanmandiri.di

import com.example.latihanmandiri.ai.AsistenGemini
import com.example.latihanmandiri.ai.AsistenLaporan
import com.example.latihanmandiri.ai.AsistenPalsu
import com.example.latihanmandiri.data.Laporan
import com.example.latihanmandiri.data.Sumber
import com.example.latihanmandiri.data.SumberLaporanJaringan
import com.example.latihanmandiri.data.SumberLaporanOffline
import com.example.latihanmandiri.data.local.DriverFactory
import com.example.latihanmandiri.data.network.LaporanApi
import com.example.latihanmandiri.data.network.buatClient
import com.example.latihanmandiri.db.LaporKampusDb
import com.example.latihanmandiri.ui.AsistenViewModel
import com.example.latihanmandiri.ui.DaftarViewModel
import com.example.latihanmandiri.ui.FormLaporanViewModel
import com.example.latihanmandiri.viewmodel.DetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun buatDataModule(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = ""
) = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> {
        val api = get<LaporanApi>()
        if (driverFactory != null) {
            val db = LaporKampusDb(driverFactory.createDriver())
            SumberLaporanOffline(db = db, api = api)
        } else {
            SumberLaporanJaringan(api)
        }
    }
    single<AsistenLaporan> {
        if (geminiApiKey.isNotBlank()) {
            AsistenGemini(get(), geminiApiKey)
        } else {
            AsistenPalsu()
        }
    }
}

val dataModule = buatDataModule()

val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id) }
}
