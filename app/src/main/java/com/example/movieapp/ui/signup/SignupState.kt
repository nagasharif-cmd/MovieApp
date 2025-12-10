package com.example.movieapp.ui.signup

data class SignupState(
    val name: String = "",
    val surname: String = "",
    val emailId: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val errorMessage: String="",
    val loading: Boolean = false,
    val toastMessage :String="",
    val signupSuccess: Boolean = false
)