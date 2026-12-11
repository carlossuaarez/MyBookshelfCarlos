package com.example.mybookshelfcarlos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.mybookshelfcarlos.data.repository.LocalBooksRepository
import com.example.mybookshelfcarlos.navigation.Routes.*
import com.example.mybookshelfcarlos.screens.addedit.AddEditScreen
import com.example.mybookshelfcarlos.screens.home.HomeScreen
import com.example.mybookshelfcarlos.screens.home.HomeViewModel
import com.example.mybookshelfcarlos.screens.login.LoginScreen
import com.example.mybookshelfcarlos.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack =  rememberNavBackStack(Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider =
            entryProvider {
                entry<Login> {
                    LoginScreen(
                        loginViewModel = LoginViewModel(),
                        goToHome = {
                            backStack.add(Home(user = it))
                        }
                    )
                }
                entry<Home> { key ->
                    HomeScreen(
                        name = key.user,
                        onBack = { backStack.removeAt(backStack.lastIndex) },
                        goToAddScreen = { backStack.add(AddEdit) },
                        goToEditScreen = { backStack.add(AddEdit) },
                        homeViewModel = HomeViewModel(LocalBooksRepository()))
                }
                entry<AddEdit> {
                    AddEditScreen()
                }
            }
    )
}
