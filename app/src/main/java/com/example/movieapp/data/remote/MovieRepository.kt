package com.example.movieapp.data.remote

import com.example.movieapp.ui.Home.Movie

class MovieRepository (private  val api: TmdbApi){
    suspend fun getTrending(): List<Movie>{
        return api.getTrendingMovies().results.map { it.toMovie() }
    }
    suspend fun getPopular(): List<Movie>{
        return api.getPopularMovies().results.map { it.toMovie() }
    }
    suspend fun getTopRated():List<Movie>{
        return api.getTopRatedMovies().results.map { it.toMovie() }
    }
    suspend fun getUpcoming():List<Movie>{
        return api.getUpcomingMovies().results.map { it.toMovie() }
    }

}