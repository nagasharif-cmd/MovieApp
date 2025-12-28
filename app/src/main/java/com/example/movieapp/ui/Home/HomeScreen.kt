package com.example.movieapp.ui.Home

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.R
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost

import coil.compose.AsyncImage
import com.example.movieapp.ViewModel.HomeViewModel
import com.example.movieapp.data.repositorry.MovieRepository
import com.example.movieapp.data.remote.RetrofitInstanceTmdb
import com.example.movieapp.data.remote.TmdbApi
import com.example.movieapp.ui.navigation.NavRoutes


@Composable
fun HomeScreen(navController: NavController) {
    val viewModel = remember {
        HomeViewModel(MovieRepository(RetrofitInstanceTmdb.api))
    }

    val state by viewModel.uistate.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)

    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding())
        )
        {
            HomeHeader()
            when {
                state.loading -> {
                    Box(modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center){
                    Text("Loading", color = Color.White)
                        CircularProgressIndicator()

                    }

                }

                state.error != null -> Text("Error :${state.error}", color = Color.Red)

                else -> {
                    LazyColumn {


                        state.trending.firstOrNull()?.let { item { FeaturedBanner(it) } }
                        item { MovieRow(title = "Trending", state.trending,navController) }
                        item { MovieRow(title = "Popular", state.popular,navController) }
                        item { MovieRow(title = "Top Rated", state.topRated,navController) }
                        item { MovieRow(title = "Upcoming", state.upcoming,navController) }

                    }
                }
            }
        }
    }
}

@Composable
fun MovieRow(title: String, movies: List<Movie>,navController: NavController) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {

        Text(
            text = title,
            fontSize = 20.sp,
            color = Color.Black,
            modifier = Modifier.padding(start = 8.dp)
        )
        Spacer(Modifier.height(6.dp))
        LazyRow(contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            items(movies) { movie -> MoviePoster(movie=movie, onClick = {
                navController.navigate(NavRoutes.MovieDetails.createRoute(movie.id) )
            }) }
        }
    }

}

@Composable
fun MoviePoster(movie: Movie,onClick :() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .width(120.dp)
            .clickable{onClick()}
    )
    {
        AsyncImage(
            model = movie.PosterUrl,
            contentDescription = movie.title,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
            , contentScale = ContentScale.Crop
        )

        Spacer(Modifier.height(4.dp))
        Text(
            text = movie.title,
            color = Color.Black,
            maxLines = 1,
            fontSize = 14.sp
        )

    }
}

@Composable
fun FeaturedBanner(movie: Movie) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(horizontal = 12.dp)
            .clip(RoundedCornerShape(12.dp
            ))

    ) {
        AsyncImage(
            model = movie.PosterUrl,
            contentDescription = movie.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop

        )

    }

}
@Composable
fun HomeHeader() {

    var menuExpanded by remember { mutableStateOf(false) }
    var profileExpanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {

        // LEFT MENU
        Box(modifier = Modifier.align(Alignment.CenterStart)) {
            IconButton(onClick = { menuExpanded = true }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = null,
                    tint = Color.Black
                )
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false }
            ) {
                DropdownMenuItem(text = { Text("Trending") }, onClick = {})
                DropdownMenuItem(text = { Text("Popular") }, onClick = {})
                DropdownMenuItem(text = { Text("Upcoming") }, onClick = {})
                DropdownMenuItem(text = { Text("Settings") }, onClick = {})
            }
        }

        // RIGHT PROFILE
        Box(modifier = Modifier.align(Alignment.CenterEnd)) {
            IconButton(onClick = { profileExpanded = true }) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    tint = Color.Black
                )
            }

            DropdownMenu(
                expanded = profileExpanded,
                onDismissRequest = { profileExpanded = false }
            ) {
                DropdownMenuItem(text = { Text("My Profile") }, onClick = {})
                DropdownMenuItem(text = { Text("Logout") }, onClick = {})
            }
        }
    }
}
