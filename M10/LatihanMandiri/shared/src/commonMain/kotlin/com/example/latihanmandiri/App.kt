package com.example.latihanmandiri

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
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
import com.example.latihanmandiri.di.buatDataModule
import com.example.latihanmandiri.di.uiModule
import com.example.latihanmandiri.navigation.RouteAsisten
import com.example.latihanmandiri.navigation.RouteBeranda
import com.example.latihanmandiri.navigation.RouteDetail
import com.example.latihanmandiri.navigation.RouteForm
import com.example.latihanmandiri.navigation.RouteProfil
import com.example.latihanmandiri.navigation.TAB
import com.example.latihanmandiri.navigation.pindahTab
import com.example.latihanmandiri.ui.AsistenViewModel
import com.example.latihanmandiri.ui.DaftarScreen
import com.example.latihanmandiri.ui.DaftarViewModel
import com.example.latihanmandiri.ui.FormLaporanScreen
import com.example.latihanmandiri.ui.FormLaporanViewModel
import com.example.latihanmandiri.ui.LayarAsisten
import com.example.latihanmandiri.ui.LayarDetail
import com.example.latihanmandiri.ui.LayarProfil
import com.example.latihanmandiri.viewmodel.DetailViewModel
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = ""
) {
    KoinApplication(application = {
        modules(
            buatDataModule(driverFactory = driverFactory, geminiApiKey = geminiApiKey),
            uiModule
        )
    }) {
        MaterialTheme {
            LaporKampusApp(
                driverFactory = driverFactory,
                geminiApiKey = geminiApiKey
            )
        }
    }
}

@Composable
fun LaporKampusApp(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = ""
) {
    val sumber: Sumber<Laporan> = remember(driverFactory) {
        val api = LaporanApi()
        if (driverFactory != null) {
            val db = LaporKampusDb(driverFactory.createDriver())
            SumberLaporanOffline(db = db, api = api)
        } else {
            SumberLaporanJaringan(api)
        }
    }
    // Ganti satu baris ini untuk menukar AsistenPalsu <-> AsistenGemini <-> AsistenGagal
    val asisten: AsistenLaporan = remember(geminiApiKey) {
        AsistenGemini(buatClient(), geminiApiKey)
    }
    val nav = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val entry by nav.currentBackStackEntryAsState()

                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                        onClick = {
                            pindahTab(nav, tab.rute)
                        },
                        icon = {
                            Icon(
                                imageVector = tab.ikon,
                                contentDescription = tab.label
                            )
                        },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RouteBeranda,
            modifier = Modifier.padding(padding)
        ) {
            composable<RouteBeranda> {
                val vm = viewModel { DaftarViewModel(sumber) }

                DaftarScreen(
                    vm = vm,
                    bukaDetail = { id ->
                        nav.navigate(RouteDetail(id))
                    },
                    bukaForm = {
                        nav.navigate(RouteForm)
                    }
                )
            }

            composable<RouteDetail> { entry ->
                val route: RouteDetail = entry.toRoute()
                val vm = viewModel(key = "detail_${route.id}") {
                    DetailViewModel(route.id)
                }
                val state by vm.uiState.collectAsState()

                LayarDetail(
                    state = state,
                    ubahStatus = vm::ubahStatus,
                    kembali = {
                        nav.popBackStack()
                    }
                )
            }

            composable<RouteForm> {
                val vm = viewModel { FormLaporanViewModel(sumber) }

                FormLaporanScreen(
                    vm = vm,
                    selesai = {
                        nav.popBackStack()
                    }
                )
            }

            composable<RouteAsisten> {
                val vm = viewModel { AsistenViewModel(asisten) }
                LayarAsisten(vm = vm)
            }

            composable<RouteProfil> {
                LayarProfil()
            }
        }
    }
}
