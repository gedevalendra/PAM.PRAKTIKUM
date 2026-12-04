package com.example.latihanmandiri

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihanmandiri.navigation.RouteBeranda
import com.example.latihanmandiri.navigation.RouteDetail
import com.example.latihanmandiri.navigation.RouteForm
import com.example.latihanmandiri.ui.FormLaporanScreen
import com.example.latihanmandiri.ui.LayarDaftar
import com.example.latihanmandiri.ui.LayarDetail

@Composable
@Preview
fun App() {
    MaterialTheme {
        Box(modifier = Modifier.safeContentPadding()) {
            LaporKampusApp()
        }
    }
}

@Composable
fun LaporKampusApp() {
    // Membuat pengontrol navigasi
    val nav = rememberNavController()

    // Menentukan seluruh halaman aplikasi
    NavHost(
        navController = nav,
        startDestination = RouteBeranda
    ) {
        // HALAMAN BERANDA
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

        // HALAMAN DETAIL
        composable<RouteDetail> { entry ->
            val route: RouteDetail = entry.toRoute()

            LayarDetail(
                id = route.id,
                kembali = {
                    nav.popBackStack()
                }
            )
        }

        // HALAMAN FORM LAPORAN
        composable<RouteForm> {
            FormLaporanScreen(
                selesai = {
                    nav.popBackStack()
                }
            )
        }
    }
}
