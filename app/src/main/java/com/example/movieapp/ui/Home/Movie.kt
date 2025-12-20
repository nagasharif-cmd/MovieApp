package com.example.movieapp.ui.Home



data class Movie(
    val id:Int,
    val title: String,
    val posterpath: String,
 // val rating: Double
)
{
    val PosterUrl: String get() = "https://image.tmdb.org/t/p/w500$posterpath"
}