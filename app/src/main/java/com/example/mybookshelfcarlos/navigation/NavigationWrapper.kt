package com.example.mybookshelfcarlos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.mybookshelfcarlos.navigation.Routes.Home
import com.example.mybookshelfcarlos.navigation.Routes.Login
import com.example.mybookshelfcarlos.screens.home.HomeScreen
import com.example.mybookshelfcarlos.screens.login.LoginScreen
import com.example.mybookshelfcarlos.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeAt(backStack.lastIndex)
            }
        },
        entryProvider = entryProvider {
            entry<Routes.Login> {
                LoginScreen(LoginViewModel()) { userName ->
                    backStack.add(Routes.Home(userName))
                }
            }
            entry<Home> { key ->
                HomeScreen(
                    name = key.name,
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.lastIndex)
                        }
                    }
                )
            }
        }
    )
}
