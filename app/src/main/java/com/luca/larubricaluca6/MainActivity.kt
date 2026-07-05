package com.luca.larubricaluca6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.luca.larubricaluca6.ui.theme.LaRubricaLuca6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LaRubricaLuca6Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onAddClick = { navController.navigate("add") },
                onContactClick = { contactId ->
                    navController.navigate("detail/$contactId")
                }
            )
        }
        composable("add") {
            AddContactScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("detail/{contactId}") { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId")?.toIntOrNull() ?: 0
            DetailScreen(
                contactId = contactId,
                onNavigateBack = { navController.popBackStack() },
                onEditClick = { id ->
                    navController.navigate("edit/$id")
                }
            )
        }
        composable("edit/{contactId}") { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId")?.toIntOrNull() ?: 0
            EditContactScreen(
                contactId = contactId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}