package com.example.movieapp.domain.model

import com.example.movieapp.ui.Home.Movie
import com.google.gson.annotations.SerializedName

data class MovieDto(
    val id: Int,
    val title :String,

val poster_path:String?)
{
    fun toMovie(): Movie{
        return Movie(
            id=id,
            title =title,
            poster_path ?: "")
    }
}
