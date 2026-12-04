package com.example.latihanmandiri.ui

import com.example.latihanmandiri.ai.AsistenGagal
import com.example.latihanmandiri.ai.AsistenPalsu
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    @Test
    fun kondisiAwalAsistenKosong() {
        // Arrange & Act
        val vm = AsistenViewModel(AsistenPalsu())

        // Assert
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        // Arrange
        val vm = AsistenViewModel(AsistenPalsu())

        // Act
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        // Assert
        val state = assertIs<AsistenUiState.Saran>(vm.ui.value)
        assertEquals("AC", state.isi.kategori)
        assertEquals("GKU 1", state.isi.gedung)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        // Arrange
        val vm = AsistenViewModel(AsistenGagal("kuota habis"))

        // Act
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        // Assert
        assertIs<AsistenUiState.Gagal>(vm.ui.value)
    }
}
