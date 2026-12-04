package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.itera.pam.p10.MockAiRepository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

data class ChatMessage(
    val isUser: Boolean,
    val text: String
)

@Composable
fun Handson3Screen() {

    var messages by remember {
        mutableStateOf(listOf<ChatMessage>())
    }

    var input by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    val repository = remember {
        MockAiRepository()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text("Hands-on 3: AI Chat")

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            itemsIndexed(messages) { _, message ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.isUser) {
                        Arrangement.End
                    } else {
                        Arrangement.Start
                    }
                ) {

                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            Text(
                                if (message.isUser) {
                                    "Kamu"
                                } else {
                                    "Asisten AI"
                                }
                            )

                            Text(message.text)
                        }
                    }
                }
            }
        }

        if (isLoading) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator()

                Text(
                    "AI sedang mengetik...",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Tulis pesan...") },
                modifier = Modifier.weight(1f),
                enabled = !isLoading
            )

            Button(
                enabled = input.isNotBlank() && !isLoading,
                onClick = {

                    val question = input.trim()

                    messages = messages + ChatMessage(
                        isUser = true,
                        text = question
                    )

                    input = ""
                    isLoading = true

                    scope.launch {

                        try {

                            val result = repository.ask(question)

                            val answer = result.fold(
                                onSuccess = { it },
                                onFailure = {
                                    "Maaf, terjadi kesalahan: ${it.message}"
                                }
                            )

                            messages = messages + ChatMessage(
                                isUser = false,
                                text = answer
                            )

                        } catch (e: CancellationException) {
                            throw e

                        } catch (e: Exception) {

                            messages = messages + ChatMessage(
                                isUser = false,
                                text = "Terjadi kesalahan: ${e.message}"
                            )

                        } finally {
                            isLoading = false
                        }
                    }
                }
            ) {
                Text("Kirim")
            }
        }
    }
}
