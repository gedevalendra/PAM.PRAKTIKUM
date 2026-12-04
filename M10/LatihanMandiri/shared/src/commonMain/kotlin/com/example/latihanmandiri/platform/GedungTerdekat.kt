package com.example.latihanmandiri.platform

import kotlin.math.pow

fun gedungTerdekat(
    posisi: Koordinat,
    gedung: Map<String, Koordinat>
): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
