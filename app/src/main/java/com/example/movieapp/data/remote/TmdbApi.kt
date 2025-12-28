package com.example.movieapp.data.remote

import com.example.movieapp.domain.model.CreditsResponse
import com.example.movieapp.domain.model.MovieDetailsResponse
import com.example.movieapp.domain.model.MovieResponse
import com.example.movieapp.ui.navigation.NavRoutes
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("movie/upcoming")
    suspend fun getUpcomingMovies(
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("trending/movie/day")
    suspend fun getTrendingMovies(): MovieResponse

    @GET("movie/{movie_id}")
    suspend fun getMovieadetails(
        @Path("movie_id")
        movieId: Int
    ): MovieDetailsResponse

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(
        @Path("movie_id")
        movieId: Int
    ): CreditsResponse

}