
package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import kotlinx.coroutines.launch

// Hands-on 3: Tampilkan Data di Compose
// dengan Loading/Error UI

@Composable
fun Handson3Screen() {

    // TODO 1: Membuat state holder
    val holder = remember {
        UserListStateHolder()
    }

    // TODO 2: Mengamati perubahan state
    val state by holder.state.collectAsState()

    // TODO 3: Memanggil load saat screen pertama kali dibuka
    LaunchedEffect(Unit) {
        holder.load()
    }

    // TODO 4: Membuat coroutine scope untuk tombol retry
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Daftar Pengguna",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        // TODO 5: Menangani tiga keadaan menggunakan when
        when (val currentState = state) {

            // KEADAAN 1: LOADING
            UiState.Loading -> {

                CircularProgressIndicator()

                Spacer(modifier = Modifier.height(12.dp))

                Text("Sedang memuat data...")
            }

            // KEADAAN 2: SUCCESS
            is UiState.Success -> {

                Text(
                    text = "Data berhasil dimuat: ${currentState.users.size} pengguna"
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(currentState.users) { user ->

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                Text(
                                    text = "ID: ${user.id}",
                                    style = MaterialTheme.typography.labelMedium
                                )

                                Text(
                                    text = user.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = user.email,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            // KEADAAN 3: ERROR
            is UiState.Error -> {

                Text(
                    text = "Terjadi Kesalahan",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = currentState.message
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        scope.launch {
                            holder.load()
                        }
                    }
                ) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
