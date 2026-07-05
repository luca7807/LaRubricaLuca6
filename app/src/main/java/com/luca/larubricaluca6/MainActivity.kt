package com.luca.larubricaluca6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.luca.larubricaluca6.Data.ContactDatabase
import com.luca.larubricaluca6.Data.ContactRepository
import com.luca.larubricaluca6.ui.theme.LaRubricaLuca6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = ContactDatabase.getDatabase(applicationContext)
        val repository = ContactRepository(database.contactDao())
        val viewModelFactory = ContactViewModelFactory(repository)

        setContent {
            LaRubricaLuca6Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModelFactory = viewModelFactory)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(viewModelFactory: ContactViewModelFactory) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            val viewModel: ContactViewModel = viewModel(factory = viewModelFactory)
            HomeScreen(
                onAddClick = { navController.navigate("add") },
                onContactClick = { contactId ->
                    navController.navigate("detail/$contactId")
                },
                viewModel = viewModel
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