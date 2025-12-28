package com.example.movieapp.ui.signup


import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movieapp.ViewModel.SignupViewModel
import com.example.movieapp.ui.navigation.NavRoutes

@Composable
fun SignupScreen(navController: NavController,
                 viewModel: SignupViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    val context = LocalContext.current
    LaunchedEffect(state.toastMessage) {
        if (state.toastMessage.isNotEmpty()) {
            Toast.makeText(context, state.toastMessage, Toast.LENGTH_SHORT).show()
            viewModel.onEvent(SignupEvent.ClearToast)
        }


    }
    LaunchedEffect(state.signupSuccess) {
        if (state.signupSuccess) {
            navController.navigate(NavRoutes.Login.route)
            {
                popUpTo(NavRoutes.Signup.route) { inclusive = true }
            }
        }
    }


        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {

                TextField(
                    value = state.name,
                    onValueChange = { viewModel.onEvent(SignupEvent.NameChanged(it)) },
                    label = { Text("Enter your name") },
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = state.surname,
                    onValueChange = { viewModel.onEvent(SignupEvent.SurnameChanged(it)) },
                    label = { Text("Enter your surname") },
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = state.emailId,
                    onValueChange = { viewModel.onEvent(SignupEvent.EmailChanged(it)) },
                    label = { Text("Enter email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = state.password,
                    onValueChange = { viewModel.onEvent(SignupEvent.PasswordChanged(it)) },
                    label = { Text("Set your password") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = state.confirmPassword,
                    onValueChange = { viewModel.onEvent(SignupEvent.ConfirmPasswordChanged(it)) },
                    label = { Text("Re-enter password") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))



                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { viewModel.onEvent(SignupEvent.Submit) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Submit")
                }
                if (state.loading) {
                    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                }
            }
        }
    }



//@Preview(showSystemUi = true)
//@Composable
//fun SignupScreenPreview() {
//   SignupScreen()
//}
