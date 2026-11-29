package com.ecoresilia.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.ecoresilia.app.BuildConfig
import com.ecoresilia.app.data.AmparaChatStore
import com.ecoresilia.app.data.AssistantNetworkRepository
import com.ecoresilia.app.data.ChatMessage
import com.ecoresilia.app.data.HouseholdProfileStore
import com.ecoresilia.app.data.SafetyAssistant
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun AmparaAssistantRoute(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val store = remember(context) {
        AmparaChatStore(context.applicationContext)
    }

    val messages = remember(store) {
        mutableStateListOf<ChatMessage>().apply {
            addAll(store.read())
        }
    }

    val network = remember {
        AssistantNetworkRepository()
    }

    val scope = rememberCoroutineScope()

    var online by rememberSaveable {
        mutableStateOf(false)
    }

    var busy by remember {
        mutableStateOf(false)
    }

    val onlineReady =
        BuildConfig.ASSISTANT_PROXY_URL.startsWith("https://") &&
        FirebaseApp.getApps(context).isNotEmpty()

    fun appendMessage(
        role: String,
        text: String
    ) {
        val nextId = (
            messages.maxOfOrNull { it.id } ?: 0L
        ) + 1L

        messages.add(
            ChatMessage(
                id = nextId,
                role = role,
                text = text.take(3500)
            )
        )

        while (messages.size > 40) {
            messages.removeAt(0)
        }

        store.save(messages.toList())
    }

    Box(modifier = modifier.fillMaxSize()) {
        AssistantScreen(
            messages = messages,
            online = online,
            busy = busy,
            onOnline = { enabled ->
                if (enabled && !onlineReady) {
                    online = false

                    appendMessage(
                        "assistant",
                        "La IA en línea aún no está configurada. " +
                        "Necesita un servidor HTTPS y Firebase. " +
                        "Puedes seguir utilizando los consejos " +
                        "preventivos sin internet."
                    )
                } else {
                    online = enabled
                }
            },
            onAsk = { question ->
                val text = question.trim().take(800)

                if (text.isNotBlank() && !busy) {
                    val previous = messages
                        .takeLast(8)
                        .asReversed()

                    appendMessage("user", text)
                    busy = true

                    scope.launch {
                        var successfulAi = false

                        try {
                            val family = HouseholdProfileStore(
                                context.applicationContext
                            ).load()

                            val urgent = listOf(
                                "atrapad",
                                "sepultad",
                                "socorro",
                                "rescate",
                                "herid",
                                "emergencia ahora"
                            ).any {
                                text.contains(
                                    it,
                                    ignoreCase = true
                                )
                            }

                            val answer = if (
                                online &&
                                onlineReady &&
                                !urgent
                            ) {
                                try {
                                    network.ask(
                                        question = text,
                                        previous = previous,
                                        place = "Perú",
                                        family = family
                                    ).also {
                                        successfulAi = true
                                    }
                                } catch (cancel: CancellationException) {
                                    throw cancel
                                } catch (_: Exception) {
                                    "No fue posible consultar la IA. " +
                                    "Esta es una orientación local, " +
                                    "no una respuesta del modelo:" +
                                    "\n\n" +
                                    SafetyAssistant.respond(
                                        text,
                                        previous,
                                        "Perú",
                                        family.people
                                    )
                                }
                            } else {
                                SafetyAssistant.respond(
                                    text,
                                    previous,
                                    "Perú",
                                    family.people
                                )
                            }

                            appendMessage(
                                if (successfulAi) {
                                    "assistant_ai"
                                } else {
                                    "assistant"
                                },
                                answer
                            )
                        } catch (cancel: CancellationException) {
                            throw cancel
                        } catch (_: Exception) {
                            appendMessage(
                                "assistant",
                                "No fue posible responder en este momento. " +
                                "Consulta la guía preventiva sin conexión."
                            )
                        } finally {
                            busy = false
                        }
                    }
                }
            },
            onClear = {
                messages.clear()
                store.clear()
            }
        )
    }
}