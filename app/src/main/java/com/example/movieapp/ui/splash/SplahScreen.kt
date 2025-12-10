package com.example.movieapp.ui.splash
import android.view.animation.OvershootInterpolator
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import com.example.movieapp.ui.navigation.NavRoutes
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(navController: NavController) {

LaunchedEffect(true) {
    delay(200)
    navController.navigate(NavRoutes.Login.route){
        popUpTo(NavRoutes.Splash.route){inclusive=true}
    }

}

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
            ,
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Welcome to Movie app :)",
            fontSize = 28.sp,
            color = Color.Green,

        )
    }
}


@Preview(showBackground = true)
@Composable
fun splashScreenPreview()
{
//    SplashScreen()
}
