package com.example.examen_22002652_idgs903

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.examen_22002652_idgs903.ui.theme.EXAMEN_22002652_IDGS903Theme
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EXAMEN_22002652_IDGS903Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    content = { padding ->
                        MainApp()
                    }
                )

            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "form") {
        composable("form") { DatosPersonalesScreen(navController) }

        composable(
            "preview/{name}/{birthYear}/{gender}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("birthYear") { type = NavType.IntType },
                navArgument("gender") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            VistaPreviaDatosScreen(
                navController,
                backStackEntry.arguments?.getString("name") ?: "",
                backStackEntry.arguments?.getInt("birthYear") ?: 0,
                backStackEntry.arguments?.getString("gender") ?: ""
            )
        }

        composable(
            "exam/{name}/{birthYear}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("birthYear") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            ExamenScreen(
                navController,
                backStackEntry.arguments?.getString("name") ?: "",
                backStackEntry.arguments?.getInt("birthYear") ?: 0
            )
        }

        composable(
            "result/{name}/{birthYear}/{score}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("birthYear") { type = NavType.IntType },
                navArgument("score") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            ResultadoScreen(
                navController = navController,
                nombre = backStackEntry.arguments?.getString("name") ?: "",
                anioNacimiento = backStackEntry.arguments?.getInt("birthYear") ?: 0,
                score = backStackEntry.arguments?.getInt("score") ?: 0
            )
        }
    }
}