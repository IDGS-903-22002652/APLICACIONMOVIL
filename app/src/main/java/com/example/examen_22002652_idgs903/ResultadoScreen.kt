package com.example.examen_22002652_idgs903

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import java.time.LocalDateTime
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.navigation.NavController // Import NavController
import androidx.compose.material3.Button // Import Button
import androidx.compose.material3.ButtonDefaults // Import ButtonDefaults


@Composable
fun ResultadoScreen(
    navController: NavController, // Add NavController parameter
    nombre: String,
    anioNacimiento: Int,
    score: Int
) {
    val edad = calcularEdad(anioNacimiento)
    val signo = obtenerSignoChino(anioNacimiento)
    val porcentaje = (score * 100) / 5

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Resultados del Examen",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡Hola, $nombre!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Tienes $edad años",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Text(
                    text = "Tu signo zodiacal chino es:",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Text(
                    text = signo,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Image(
                    painter = painterResource(id = when(signo) {
                        "Rata" -> R.drawable.rata
                        "Buey" -> R.drawable.buey
                        "Tigre" -> R.drawable.tigre
                        "Conejo" -> R.drawable.conejo
                        "Dragón" -> R.drawable.dragon
                        "Serpiente" -> R.drawable.serpiente
                        "Caballo" -> R.drawable.caballo
                        "Cabra" -> R.drawable.cabra
                        "Mono" -> R.drawable.mono
                        "Gallo" -> R.drawable.gallo
                        "Perro" -> R.drawable.perro
                        "Cerdo" -> R.drawable.cerdo
                        else -> R.drawable.default_sign
                    }),
                    contentDescription = "Signo zodiacal chino de $nombre",
                    modifier = Modifier
                        .size(180.dp)
                        .padding(8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Tu Calificación",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                LinearProgressIndicator(
                    progress = porcentaje / 100f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(24.dp)
                        .clip(MaterialTheme.shapes.extraLarge),
                    color = when {
                        porcentaje >= 80 -> Color(0xFF4CAF50)
                        porcentaje >= 50 -> Color(0xFFFFC107)
                        else -> Color(0xFFF44336)
                    },
                    trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "$score de 5 respuestas correctas",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        score >= 4 -> Color(0xFF4CAF50)
                        score >= 2 -> Color(0xFFFFC107)
                        else -> Color(0xFFF44336)
                    },
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "$porcentaje% de aciertos",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // New Button to return to the form and "restart"
        Button(
            onClick = {
                // Pop all destinations up to the "datosPersonales" route and then navigate to it.
                // This clears the back stack, making it feel like a new start.
                navController.popBackStack(route = "datosPersonales", inclusive = false)
                navController.navigate("datosPersonales") {
                    // This ensures that if the route already exists, it is not added again
                    launchSingleTop = true
                    // This clears the back stack up to the initial route
                    popUpTo("datosPersonales") { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape = MaterialTheme.shapes.large
        ) {
            Text("Regresar al Formulario y Reiniciar")
        }
    }
}

fun calcularEdad(anioNacimiento: Int): Int {
    return LocalDateTime.now().year - anioNacimiento
}

fun obtenerSignoChino(anio: Int): String {
    val signos = listOf("Rata", "Buey", "Tigre", "Conejo", "Dragón", "Serpiente",
        "Caballo", "Cabra", "Mono", "Gallo", "Perro", "Cerdo")
    return signos[(anio - 1900) % 12]
}