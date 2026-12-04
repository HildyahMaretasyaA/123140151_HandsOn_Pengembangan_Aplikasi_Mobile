package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {

    val izinKamera = hasCameraPermission()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Hands-on 2: Permission Check")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Status izin kamera: ${
                if (izinKamera) "Diberikan" else "Belum diberikan"
            }"
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (izinKamera) {

            Text(
                text = "Izin kamera sudah diberikan. " +
                    "Aplikasi dapat menggunakan kamera."
            )

        } else {

            Text(
                text = "Izin kamera belum diberikan. " +
                    "Silakan aktifkan izin kamera melalui pengaturan aplikasi."
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

            }
        ) {
            Text("Simulasikan Minta Izin")
        }
    }
}
