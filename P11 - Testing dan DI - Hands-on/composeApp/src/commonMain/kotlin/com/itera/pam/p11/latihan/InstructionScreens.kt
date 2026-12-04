package com.itera.pam.p11.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Handson1Screen() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Hands-on 1: Unit Test Dasar — Counter",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Latihan ini mempelajari pengujian fungsi dasar " +
                    "yang dapat diterapkan pada fitur perhitungan " +
                    "keuangan mahasiswa, seperti pemasukan, " +
                    "pengeluaran, dan saldo."
        )

        Text(
            text = "Buka: composeApp/src/commonTest/kotlin/.../" +
                    "p11/latihan/CounterTest.kt"
        )

        Text(
            text = "Lengkapi 3 TODO menggunakan pola Arrange, Act, " +
                    "Assert. Jalankan pengujian melalui IDE atau " +
                    "./gradlew :composeApp:desktopTest."
        )
    }
}

@Composable
fun Handson2Screen() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Hands-on 2: Test Double — Fake ClockProvider",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Latihan ini mempelajari penggunaan objek palsu " +
                    "untuk mengontrol waktu dalam pengujian. " +
                    "Konsep ini dapat diterapkan untuk menguji " +
                    "tanggal dan waktu pencatatan transaksi keuangan."
        )

        Text(
            text = "Buka: composeApp/src/commonTest/kotlin/.../" +
                    "p11/latihan/SessionLoggerTest.kt"
        )

        Text(
            text = "Lengkapi class FakeClockProvider dengan " +
                    "mendelegasikan waktu ke TestTimeSource. " +
                    "Lengkapi seluruh test, kemudian jalankan."
        )
    }
}

@Composable
fun Handson3Screen() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Hands-on 3: Dependency Injection — Koin",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Latihan ini mempelajari pengelolaan dependensi " +
                    "menggunakan Koin. Konsep ini digunakan dalam " +
                    "aplikasi pencatatan keuangan mahasiswa untuk " +
                    "menghubungkan Repository dan ViewModel."
        )

        Text(
            text = "Buka: composeApp/src/commonTest/kotlin/.../" +
                    "p11/latihan/KoinModuleTest.kt"
        )

        Text(
            text = "Lengkapi property menggunakan by inject<T>() " +
                    "dan konfigurasi startKoin(...) pada setup(). " +
                    "Jangan lupa memanggil stopKoin() setelah test selesai."
        )
    }
}
