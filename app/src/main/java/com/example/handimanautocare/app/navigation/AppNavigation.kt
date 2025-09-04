package com.example.handimanautocare.app.navigation


import LoginViewModel
import LoginViewModelFactory
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.handimanautocare.GuestServiceScreen
import com.example.handimanautocare.LoginScreen
import com.example.handimanautocare.SignupScreen
import com.example.handimanautocare.ui.users.MembersScreen


@Composable
fun AppNavigation(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            val viewModel: LoginViewModel = viewModel(factory = LoginViewModelFactory())
            LoginScreen(navController, viewModel, onLoginSuccess = {
                navController.navigate("member_screen") {
                    popUpTo("login") { inclusive = true }
                }
            }
            )
        }
        composable("signup") {
            SignupScreen(navController = navController)
        }

        composable("guest_screen") {
            GuestServiceScreen(navController = navController)
        }

        composable("member_screen") {
            MembersScreen(
                navController = navController,
                //onToggleTheme = onToggleTheme,
               // isDarkTheme = isDarkTheme // no-op if not provided


            )
        }
    }

}
