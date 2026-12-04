package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p7.db.AppDatabase


@Composable
fun Handson3Screen(database: AppDatabase) {

    val repository = remember {
        CatatanRepository(database)
    }

    val catatanList by repository
        .getAll()
        .collectAsState(initial = emptyList())

    var judul by remember {
        mutableStateOf("")
    }

    var isi by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Catatan Offline",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = judul,
            onValueChange = {
                judul = it
            },
            label = {
                Text("Judul Catatan")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = isi,
            onValueChange = {
                isi = it
            },
            label = {
                Text("Isi Catatan")
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                if (judul.isNotBlank() && isi.isNotBlank()) {

                    repository.tambah(
                        judul = judul,
                        isi = isi
                    )

                    judul = ""
                    isi = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Catatan")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Daftar Catatan (${catatanList.size})",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = catatanList,
                key = { it.id }
            ) { catatan ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = catatan.judul,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = catatan.isi,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {

                            Button(
                                onClick = {
                                    repository.hapus(catatan.id)
                                }
                            ) {
                                Text("Hapus")
                            }
                        }
                    }
                }
            }
        }
    }
}
