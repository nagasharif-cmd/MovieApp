package com.example.movieapp.ui.navigation

sealed class NavRoutes(val route: String) {
    object Splash : NavRoutes("splash")
    object Login : NavRoutes("login")
    object Signup : NavRoutes("signup")
    object Home: NavRoutes( "home")

    object MovieDetails : NavRoutes("movie_details/{movieId}"){
        fun createRoute(movieId : Int): String{
            return "movie_details/$movieId"
        }
    }
}
