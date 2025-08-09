package com.throughbit.demo.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.throughbit.demo.auth.LoginScreen
import com.throughbit.demo.auth.RegisterScreen
import com.throughbit.demo.presentation.chat.ChatScreen
import com.throughbit.presentation.auth.SplashScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("chat") { ChatScreen() }
    }
}