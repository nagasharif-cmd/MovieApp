package com.example.movieapp.ui.login


import android.widget.Toast
import androidx.compose.foundation.Image

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movieapp.ui.theme.AppmainColor

import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.room.util.getColumnIndex
import com.example.movieapp.R
import com.example.movieapp.ViewModel.LoginViewmodel
import com.example.movieapp.ui.Home.FeaturedBanner
import com.example.movieapp.ui.navigation.NavRoutes
import com.example.movieapp.ui.theme.Pink40
import com.example.movieapp.ui.theme.Pink80
import com.example.movieapp.ui.theme.splah1


@Composable
fun LoginScreen(
    navController: NavHostController,
    viewmodel: LoginViewmodel = viewModel()
) {

    val state by viewmodel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(state.toastMessage) {
        if (state.toastMessage.isNotEmpty()) {
            Toast.makeText(context, state.toastMessage, Toast.LENGTH_SHORT).show()
            viewmodel.onEvent(LoginEvent.ClearToast)
        }
    }
    //navigation on success
    LaunchedEffect(state.loginSuccess) {
        if (state.loginSuccess) {
            navController.navigate((NavRoutes.Home.route)) {
                popUpTo(NavRoutes.Login.route) { inclusive = true }
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
    )
    {
        Image(
            painter = painterResource(id = R.drawable.login_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.55f))
        )
//main content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(),
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
                    start = 24.dp,
                    end = 24.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {


            Image(
                painter = painterResource(R.drawable.movies_app),
                contentDescription = null,
                modifier = Modifier
                    .size(90.dp)
                    .height(20.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))


            Text(
                text = "Welcome to",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 22.sp
            )
            Text(
                text = "MovieApp",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF9800),
            )


            Spacer(Modifier.height(20.dp))


            TextField(
                value = state.emailId,
                onValueChange = { viewmodel.onEvent(LoginEvent.EmailChanged(it)) },
                label = { Text("Enter emailId") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(12.dp)


            )
            Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = state.password,
                onValueChange = { viewmodel.onEvent(LoginEvent.PasswordChanged(it)) },
                label = { Text("Enter password") },

                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp), shape = RoundedCornerShape(12.dp )
            )

            Spacer(modifier = Modifier.height(18.dp))


            Button(
                onClick = { viewmodel.onEvent(LoginEvent.Submit) },

                modifier = Modifier.fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE53935)
                )
            ) {
                Text("Login", fontSize = 18.sp)
            }


            if (state.loading) {
                Spacer(modifier = Modifier.height(12.dp))
                CircularProgressIndicator()
            }
            Spacer(modifier = Modifier.height(18.dp))

            Row(horizontalArrangement = Arrangement.SpaceEvenly) {


                Image(
                    painter = painterResource(R.drawable.gmail),
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .height(30.dp)

                )
                Spacer(modifier = Modifier.width(20.dp))

                Image(
                    painter = painterResource(R.drawable.whatsapp),
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .height(30.dp)

                )
                Spacer(modifier = Modifier.width(20.dp))
                Image(
                    painter = painterResource(R.drawable.fb),
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .height(30.dp)

                )
                Spacer(modifier = Modifier.width(20.dp))

            }

            Button(
                onClick = {
                    navController.navigate(NavRoutes.Signup.route)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp)

                ) {
                Text("SignUp", fontSize = 20.sp)
            }
        }

    }
}


