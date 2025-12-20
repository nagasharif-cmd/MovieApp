package com.example.movieapp

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.remote.RetrofitInstanceTmdb
import kotlinx.coroutines.launch

class TestViewmodel: ViewModel() {
    init {
        viewModelScope.launch { try {

            val response = RetrofitInstanceTmdb.api.getPopularMovies()


        } catch (e:Exception){
            Log.e("errorrr",e.message?: "unknown")
        } }
    }
}