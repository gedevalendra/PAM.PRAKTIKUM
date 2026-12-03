package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {
    // Gaya 1: MutableState<String> dengan .value
    val judulGaya1 = rememberSaveable { mutableStateOf("") }

    // Gaya 2: Property delegate (by) dengan getValue & setValue
    var judulGaya2 by rememberSaveable { mutableStateOf("") }

    // Gaya 3: Destructuring declaration (value, setValue)
    val (judulGaya3, setJudulGaya3) = rememberSaveable { mutableStateOf("") }

    Column {
        // Gaya 1
        TextField(
            value = judulGaya1.value,
            onValueChange = { judulGaya1.value = it },
            label = { Text("Judul (Gaya 1: .value)") }
        )
        Text("${judulGaya1.value.length} dari 40 karakter")

        // Gaya 2
        TextField(
            value = judulGaya2,
            onValueChange = { judulGaya2 = it },
            label = { Text("Judul (Gaya 2: by)") }
        )
        Text("${judulGaya2.length} dari 40 karakter")

        // Gaya 3
        TextField(
            value = judulGaya3,
            onValueChange = { setJudulGaya3(it) },
            label = { Text("Judul (Gaya 3: destructuring)") }
        )
        Text("${judulGaya3.length} dari 40 karakter")
    }
}
