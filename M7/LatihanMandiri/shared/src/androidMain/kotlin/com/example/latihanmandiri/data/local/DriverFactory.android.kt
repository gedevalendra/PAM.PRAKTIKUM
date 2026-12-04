package com.example.latihanmandiri.data.local

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.latihanmandiri.db.LaporKampusDb

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = LaporKampusDb.Schema,
            context = context,
            name = "laporkampus.db"
        )
    }
}
