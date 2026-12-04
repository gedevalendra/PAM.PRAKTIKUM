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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihanmandiri.data.local.DriverFactory
import com.example.latihanmandiri.di.buatDataModule
import com.example.latihanmandiri.di.uiModule
import com.example.latihanmandiri.navigation.RouteAsisten
import com.example.latihanmandiri.navigation.RouteBeranda
import com.example.latihanmandiri.navigation.RouteDetail
import com.example.latihanmandiri.navigation.RouteForm
import com.example.latihanmandiri.navigation.RouteProfil
import com.example.latihanmandiri.navigation.TAB
import com.example.latihanmandiri.navigation.pindahTab
import com.example.latihanmandiri.ui.DaftarScreen
import com.example.latihanmandiri.ui.FormLaporanScreen
import com.example.latihanmandiri.ui.LayarAsisten
import com.example.latihanmandiri.ui.LayarDetail
import com.example.latihanmandiri.ui.LayarProfil
import com.example.latihanmandiri.viewmodel.DetailViewModel
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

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
            LaporKampusApp()
        }
    }
}

@Composable
fun LaporKampusApp() {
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
                DaftarScreen(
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
                val vm: DetailViewModel = koinViewModel(key = "detail_${route.id}") {
                    parametersOf(route.id)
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
                FormLaporanScreen(
                    selesai = {
                        nav.popBackStack()
                    }
                )
            }

            composable<RouteAsisten> {
                LayarAsisten()
            }

            composable<RouteProfil> {
                LayarProfil()
            }
        }
    }
}
