
package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: Ktor Client Dasar & GET Request

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// TODO 1: Membuat HttpClient dengan ContentNegotiation
val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
            }
        )
    }
}

// TODO 2: Mengambil data user dari API menggunakan GET
suspend fun fetchUsers(): List<RemoteUser> {
    return client
        .get("https://jsonplaceholder.typicode.com/users")
        .body<List<RemoteUser>>()
}

// Tampilan Hands-on 1
@Composable
fun Handson1Screen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Text("API: https://jsonplaceholder.typicode.com/users")
        Text("HttpClient berhasil dibuat.")
    }
}
