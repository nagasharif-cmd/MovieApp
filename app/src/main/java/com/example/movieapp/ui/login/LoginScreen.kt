package com.example.movieapp.ui.login


import android.widget.Toast
import androidx.compose.foundation.Image

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email

import androidx.compose.material3.Button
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.example.movieapp.R
import com.example.movieapp.ui.navigation.NavRoutes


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
            navController.navigate((NavRoutes.Login.route)) {
                popUpTo(NavRoutes.Login.route) { inclusive = true }
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {

//top bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                .align(Alignment.TopStart)
                .background(AppmainColor), contentAlignment = Alignment.Center
        )
        {
            Text(
                "Movie App",
                fontSize = 25.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        //main

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 170.dp, bottom = 170.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(50.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .align(Alignment.Center),
                colors = CardDefaults.cardColors(
                    containerColor = Color.LightGray
                ),


                ) {
                Column() {
                    TextField(
                        value = state.emailId,
                        onValueChange = { viewmodel.onEvent(LoginEvent.EmailChanged(it)) },
                        label = { Text("Enter emailId") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)

                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    TextField(
                        value = state.password,
                        onValueChange = { viewmodel.onEvent(LoginEvent.PasswordChanged(it)) },
                        label = { Text("Enter password") },

                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))


                    Button(
                        onClick = { viewmodel.onEvent(LoginEvent.Submit) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Login")
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    if (state.loading) {
                        CircularProgressIndicator(modifier = Modifier.padding(12.dp))
                    }

                    Row() {
                        Text(
                            "sign in with:", fontSize = 20.sp, color = Color.DarkGray
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = null,
                            modifier = Modifier
                                .size(20.dp)
                                .height(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))

                        Image(
                            painter = painterResource(R.drawable.facebook),
                            contentDescription = null,
                            modifier = Modifier
                                .size(20.dp)
                                .height(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))


                    }

                    Button(
                        onClick = {
                            navController.navigate(NavRoutes.Signup.route)
                        }, modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("SignUp")
                    }

                }
            }
        }


//bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                .align(Alignment.BottomStart)
                .background(AppmainColor), contentAlignment = Alignment.Center
        )
        {
            Text(
                "Powered by Sharif",
                fontSize = 25.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }


    }
}


//
//
//
//@Preview(showBackground = true)
//@Composable
//fun LoginScreenPreview()
//{
//    LoginScreen( )
//}