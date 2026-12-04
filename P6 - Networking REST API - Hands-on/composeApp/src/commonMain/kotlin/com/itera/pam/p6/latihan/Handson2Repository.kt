
package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Hands-on 2: Repository Pattern & Loading State

// Repository untuk mengambil data user
class UserRepository {

    suspend fun getUsers(): List<RemoteUser> {
        return fetchUsers()
    }
}

// State aplikasi
sealed class UiState {

    data object Loading : UiState()

    data class Success(
        val users: List<RemoteUser>
    ) : UiState()

    data class Error(
        val message: String
    ) : UiState()
}

// State Holder
class UserListStateHolder(
    private val repository: UserRepository = UserRepository()
) {

    private val _state =
        MutableStateFlow<UiState>(UiState.Loading)

    val state: StateFlow<UiState> =
        _state.asStateFlow()

    suspend fun load() {

        // TODO 1: Mengatur state menjadi Loading
        _state.value = UiState.Loading

        try {

            // TODO 2: Mengambil data dari repository
            val users = repository.getUsers()

            // TODO 3: Jika berhasil, ubah menjadi Success
            _state.value = UiState.Success(users)

        } catch (e: CancellationException) {

            // Jangan menelan pembatalan coroutine
            throw e

        } catch (e: Exception) {

            // TODO 4: Jika gagal, ubah menjadi Error
            _state.value = UiState.Error(
                e.message ?: "Terjadi kesalahan"
            )
        }
    }
}

// Tampilan Hands-on 2
@Composable
fun Handson2Screen() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Hands-on 2: Repository Pattern & Loading State")
        Text("UserRepository berhasil dibuat.")
        Text("State: Loading, Success, dan Error.")
    }
}
