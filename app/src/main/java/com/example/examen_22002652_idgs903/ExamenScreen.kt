package com.example.examen_22002652_idgs903

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButtonDefaults



@Composable
fun ExamenScreen(
    navController: NavController,
    nombre: String,
    anioNacimiento: Int
) {
    var respuestas = remember { mutableStateListOf<Int?>(null, null, null, null, null, null) }
    val preguntas = listOf(
        "¿Cuál es la suma de 2 + 2?" to listOf("8", "6", "4", "3"),
        "¿Capital de Francia?" to listOf("Londres", "Berlín", "París", "Madrid"),
        "¿Color primario?" to listOf("Verde", "Rojo", "Morado", "Naranja"),
        "¿Planeta más grande del sistema solar?" to listOf("Tierra", "Marte", "Júpiter", "Saturno"),
        "¿Autor de 'Cien años de soledad'?" to listOf("Pablo Neruda", "Gabriel García Márquez", "Mario Vargas Llosa", "Julio Cortázar"),
        "¿Cuál es la capital de México?" to listOf("Guadalajara", "Monterrey", "Ciudad de México", "Cancún")

    )
    val respuestasCorrectas = listOf(2, 2, 1, 2, 1, 2)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "Examen de Conocimientos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Responde las siguientes preguntas:",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        preguntas.forEachIndexed { index, (pregunta, opciones) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Pregunta ${index + 1}: $pregunta",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    opciones.forEachIndexed { i, opcion ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { respuestas[index] = i }
                                .padding(vertical = 8.dp)
                        ) {
                            RadioButton(
                                selected = respuestas[index] == i,
                                onClick = { respuestas[index] = i },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MaterialTheme.colorScheme.primary
                                )
                            )
                            Text(
                                text = opcion,
                                modifier = Modifier.padding(start = 8.dp),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val score = respuestas.zip(respuestasCorrectas).count { it.first == it.second }
                navController.navigate("result/$nombre/$anioNacimiento/$score")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = respuestas.all { it != null },
            shape = MaterialTheme.shapes.large
        ) {
            Text("Terminar Examen", style = MaterialTheme.typography.labelLarge)
        }
    }
}