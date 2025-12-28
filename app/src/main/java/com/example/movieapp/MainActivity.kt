package com.example.movieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieapp.ui.Home.HomeScreen
import com.example.movieapp.ui.MovieDetailsScreen
import com.example.movieapp.ui.login.LoginScreen
import com.example.movieapp.ui.navigation.NavRoutes
import com.example.movieapp.ui.signup.SignupScreen
import com.example.movieapp.ui.splash.SplashScreen

class  MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = NavRoutes.Splash.route )
            {
                composable(NavRoutes.Splash.route) {
                    SplashScreen(navController)
                }
                composable(NavRoutes.Login.route) {
                    LoginScreen(navController)
                }
                composable(NavRoutes.Signup.route) {
                    SignupScreen(navController)}
                composable (NavRoutes.Home.route){
                    HomeScreen(navController) }

                composable(route = NavRoutes.MovieDetails.route,
                    arguments = listOf(navArgument("movieId")
                    {
                        type = NavType.IntType
                    })){
                    MovieDetailsScreen(navController)
                }
            }
        }
    }
}