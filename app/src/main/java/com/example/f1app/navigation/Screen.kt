package com.example.f1app.navigation

sealed class Screen(val route: String)  {
    object Login : Screen("login")
    object Home : Screen("home")
    object Calendar : Screen("calendar")
    object Drivers: Screen("drivers")
    object Teams: Screen("teams")

}