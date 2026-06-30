package com.exemplo.hubappscompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Etapa 1: Enum com as rotas/telas disponíveis
enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

// Etapa 2: Tela Inicial de Seleção (Menu)
@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)) // Fundo cinza azulado claro
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )
        Spacer(modifier = Modifier.height(32.dp))
        // Botão para o App 1
        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Botão para o App 2
        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Botão para o App 3
        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}

// Etapa 3: Aplicativo 1 - O Contador de Cliques
@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Contador de Cliques", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Cliques: $cliques", fontSize = 36.sp, color = Color(0xFF3B82F6))
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Botão de navegação reversa
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// Desafio 1: Conversor de Temperatura (Celsius -> Fahrenheit)
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    var textoCelsius by remember { mutableStateOf("") }
    var mensagemResultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Conversor de Temperatura", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = textoCelsius,
            onValueChange = { textoCelsius = it },
            label = { Text("Temperatura em °C") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val celsius = textoCelsius.toDoubleOrNull()
                if (celsius != null) {
                    val fahrenheit = (celsius * 1.8) + 32
                    mensagemResultado = "$celsius°C equivalem a ${"%.1f".format(fahrenheit)}°F"
                } else {
                    mensagemResultado = "Digite um valor numérico válido."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Converter")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (mensagemResultado.isNotEmpty()) {
            Text(
                text = mensagemResultado,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0284C7)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// Desafio 2: Dado Virtual
@Composable
fun TelaDado(onVoltar: () -> Unit) {
    var valorSorteado by remember { mutableStateOf(1) }
    var jaJogou by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Dado Virtual", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (jaJogou) "$valorSorteado" else "🎲",
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )

        // Desafio Extra: mensagem comemorativa se sortear 6
        if (jaJogou && valorSorteado == 6) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Parabéns! Você tirou o número da sorte! 🎉",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFCA8A04)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                valorSorteado = (1..6).random()
                jaJogou = true
            }
        ) {
            Text("Rolar Dado")
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// Etapa 4: Orquestração central na MainActivity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Inicializa a variável controladora de tela
                    var telaAtual by remember { mutableStateOf(Tela.MENU) }

                    // Analisa o estado atual e desenha a tela correspondente
                    when (telaAtual) {
                        Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                        Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                        Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                        Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
                    }
                }
            }
        }
    }
}
