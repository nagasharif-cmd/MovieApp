package com.example.movieapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.repositorry.MovieRepository
import com.example.movieapp.ui.Home.HomeScreenState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: MovieRepository): ViewModel() {
    private val _uistate = MutableStateFlow(HomeScreenState())
    val uistate: StateFlow<HomeScreenState> =_uistate

    init {
        loadMovies()
    }
    private fun loadMovies(){
        viewModelScope.launch { _uistate.update { it.copy(loading = true) }

        try {
            val trending =repository.getTrending()
            val popular = repository.getPopular(1)
            val topRated = repository.getTopRated(1)
            val upcoming = repository.getUpcoming(1)

            _uistate.update { it.copy(loading = false,
                trending = trending,
                popular = popular,
                topRated = topRated,
                upcoming = upcoming) }

        }
        catch (e:Exception)
        {
            _uistate.update { it.copy(loading = false,
                error = e.message) }
        }}
    }

}