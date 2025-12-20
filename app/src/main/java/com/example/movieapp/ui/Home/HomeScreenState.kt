package com.example.movieapp.ui.Home



data class HomeScreenState(
    val trending: List<Movie> =emptyList(),
    val popular: List<Movie> = emptyList(),
    val topRated: List<Movie> = emptyList(),
    val upcoming: List<Movie> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null

)

