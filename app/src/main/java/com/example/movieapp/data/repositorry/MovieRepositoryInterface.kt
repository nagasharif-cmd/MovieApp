package com.example.movieapp.data.repositorry

import com.example.movieapp.domain.model.CastDto
import com.example.movieapp.domain.model.MovieDetailsResponse
import com.example.movieapp.ui.Home.Movie

interface MovieRepositoryInterface {
    suspend fun getPopular(page: Int): List<Movie>

    suspend fun getTopRated(page: Int): List<Movie>

    suspend fun getUpcoming(page: Int): List<Movie>

    suspend fun getTrending(): List<Movie>

    suspend fun getMovieDetails(movieId: Int): MovieDetailsResponse

    suspend fun getMovieCredits(movieId: Int): List<CastDto>
}