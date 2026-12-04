package com.example.latihanmandiri

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihanmandiri.navigation.RouteAsisten
import com.example.latihanmandiri.navigation.RouteBeranda
import com.example.latihanmandiri.navigation.RouteDetail
import com.example.latihanmandiri.navigation.RouteForm
import com.example.latihanmandiri.navigation.RouteProfil
import com.example.latihanmandiri.navigation.TAB
import com.example.latihanmandiri.ui.FormLaporanScreen
import com.example.latihanmandiri.ui.LayarAsisten
import com.example.latihanmandiri.ui.LayarDaftar
import com.example.latihanmandiri.ui.LayarDetail
import com.example.latihanmandiri.ui.LayarProfil

@Composable
@Preview
fun App() {
    MaterialTheme {
        LaporKampusApp()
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
                            // Navigate polos (belum pakai pindahTab)
                            nav.navigate(tab.rute)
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
                LayarDaftar(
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

                LayarDetail(
                    id = route.id,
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
