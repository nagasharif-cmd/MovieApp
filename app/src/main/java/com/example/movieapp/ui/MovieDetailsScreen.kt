package com.example.movieapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movieapp.ViewModel.HomeViewModel
import com.example.movieapp.ViewModel.MovieDetailsViewModel
import com.example.movieapp.ui.navigation.NavRoutes

@Composable
fun MovieDetailsScreen(navController: NavController,
                      viewModel: MovieDetailsViewModel =viewModel())
 {
    val movieViewModel: MovieDetailsViewModel =viewModel()
     Box(modifier = Modifier.fillMaxSize()
         .background(color = Color.White))
     {
         Text(
             text = "Movie Details Screen",
             color = Color.Black,
             modifier = Modifier.align (Alignment.Center)
         )
     }

}

