package com.abhi.focusos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.abhi.focusos.model.Routes
import com.abhi.focusos.screens.login.LoginScreen
import com.abhi.focusos.screens.onboarding.OnboardingScreen
import com.abhi.focusos.screens.register.RegisterScreen
import com.abhi.focusos.screens.splash.SplashScreen
import com.abhi.focusos.screens.main.MainScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }

        composable(Routes.ONBOARDING) {
            OnboardingScreen(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }

        composable(Routes.MAIN) {
            MainScreen()
        }
    }
}