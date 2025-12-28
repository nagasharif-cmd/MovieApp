package com.example.movieapp.data.repositorry

import android.adservices.adid.AdId
import com.example.movieapp.data.remote.TmdbApi
import com.example.movieapp.domain.model.CastDto
import com.example.movieapp.domain.model.MovieDetailsResponse
import com.example.movieapp.ui.Home.Movie

class MovieRepository (private  val api: TmdbApi): MovieRepositoryInterface{
  override  suspend fun getTrending(): List<Movie>{
        return api.getTrendingMovies().results.map { it.toMovie() }
    }
   override suspend fun getPopular(page: Int): List<Movie>{
        return api.getPopularMovies(page).results.map { it.toMovie() }
    }
   override suspend fun getTopRated(page: Int):List<Movie>{
        return api.getTopRatedMovies(page).results.map { it.toMovie() }
    }
    override suspend fun getUpcoming(page: Int):List<Movie>{
        return api.getUpcomingMovies(page).results.map { it.toMovie() }
    }
    override suspend fun getMovieDetails(movieId: Int): MovieDetailsResponse
    {
        return api.getMovieadetails(movieId)
    }
    override suspend fun getMovieCredits(movieId: Int): List<CastDto>{

return api.getMovieCredits(movieId).cast
    }

}