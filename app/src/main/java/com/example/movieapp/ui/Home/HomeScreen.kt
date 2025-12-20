package com.example.movieapp.ui.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import coil.compose.AsyncImage
import com.example.movieapp.data.remote.MovieRepository
import com.example.movieapp.data.remote.RetrofitInstanceTmdb
import com.example.movieapp.data.remote.TmdbApi


@Composable
fun HomeScreen(navController: NavController) {
    val viewModel = remember {
        HomeViewModel(MovieRepository(RetrofitInstanceTmdb.api))
    }

    val state by viewModel.uistate.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .background(
                Color(0xFF101010)
            )
    ) {
        when {
            state.loading -> {
                Text("Loading", color = Color.White)
            }

            state.error != null -> Text("Error :${state.error}", color = Color.Red)

        else -> {
        LazyColumn {
            item { Searchbar() }
            state.trending.firstOrNull()?.let { item { FeaturedBanner(it) } }


            item { MovieRow(title = "Trending",state.trending ) }
            item { MovieRow(title = "Popular", state.popular) }
            item { MovieRow(title = "Top Rated", state.topRated) }
            item { MovieRow(title = "Upcoming",state.upcoming) }

        }
    }}
    }
}

@Composable
fun MovieRow(title: String, movies: List<Movie>) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {

        Text(
            text = title,
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(start = 8.dp)
        )
        Spacer(Modifier.height(6.dp))
        LazyRow {

            items(movies) { movies -> MoviePoster(movies) }
        }
    }

}

@Composable
fun MoviePoster(movie: Movie
             ) {
    Column(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .width(120.dp)
    )
    {
        AsyncImage(
            model = movie.PosterUrl, contentDescription = movie.title,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
        )

        Spacer(Modifier.height(4.dp))
        Text(
            text = movie.title,
            color = Color.White,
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
            .padding(12.dp)
            .clip(
                RoundedCornerShape(14.dp)
            )
    ) {
        AsyncImage(
            model = movie.PosterUrl,
            contentDescription = movie.title,
            modifier = Modifier.fillMaxSize()
        )

    }

}

@Composable
fun Searchbar() {

    var query by remember { mutableStateOf("") }

    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        placeholder = {
            Text("Search Movie", color = Color.White)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        singleLine = true,
        shape = RoundedCornerShape(12.dp)
    )
}


//@Preview(showSystemUi = true)
//@Composable
//fun Preview(){
//    HomeScreen()
//}