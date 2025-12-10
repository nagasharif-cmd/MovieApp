package com.example.movieapp.ui.HomeScreen



data class HomeScreenState(
    val trending: List<Movie> =emptyList(),
    val popular: List<Movie> = emptyList(),
    val topRated: List<Movie> = emptyList(),
    val upcoming: List<Movie> = emptyList(),
    val loading: Boolean = true,
    val error: String = ""
)

