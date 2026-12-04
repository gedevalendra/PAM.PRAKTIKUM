package com.example.latihanmandiri.di

import com.example.latihanmandiri.ai.AsistenGagal
import com.example.latihanmandiri.ai.AsistenLaporan
import com.example.latihanmandiri.data.Laporan
import com.example.latihanmandiri.data.Sumber
import com.example.latihanmandiri.data.SumberUji
import com.example.latihanmandiri.ui.AsistenUiState
import com.example.latihanmandiri.ui.AsistenViewModel
import com.example.latihanmandiri.ui.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin {
            modules(uiModule, modulUji)
        }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }
}
