package com.example.movieapp.ui.Home

import android.view.View
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.remote.MovieRepository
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
            val popular = repository.getPopular()
            val topRated = repository.getTopRated()
            val upcoming = repository.getUpcoming()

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