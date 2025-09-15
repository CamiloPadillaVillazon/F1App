package com.example.f1app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.f1app.features.login.application.LoginScreen

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // Login
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
//                    navController.navigate(Screen.Home.route) {
//                        // Evitar volver al login después de iniciar sesión
//                        popUpTo(Screen.Login.route) { inclusive = true }
//                    }
                }
            )
        }
    }
}

//@Composable
//private fun HomeScreenPlaceholder() {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ) {
//        Text(text = "Home (placeholder) — aquí irá la próxima carrera")
//    }
//}