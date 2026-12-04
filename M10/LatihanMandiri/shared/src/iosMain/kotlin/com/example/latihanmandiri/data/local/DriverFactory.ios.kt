package com.example.latihanmandiri.data.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.latihanmandiri.db.LaporKampusDb

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            schema = LaporKampusDb.Schema,
            name = "laporkampus.db"
        )
    }
}
