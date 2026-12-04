package com.example.latihanmandiri.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class Tab(
    val label: String,
    val ikon: ImageVector,
    val rute: Any
)

val TAB = listOf(
    Tab("Beranda", Icons.Default.Home, RouteBeranda),
    Tab("Asisten", Icons.AutoMirrored.Filled.Chat, RouteAsisten),
    Tab("Profil", Icons.Default.Person, RouteProfil)
)
