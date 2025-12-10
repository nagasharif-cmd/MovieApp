package com.example.movieapp.ui.login

data class LoginState(
    val emailId:String="",
    val password:String="",
    val errorMessage: String="",
    val loading: Boolean = false,
    val toastMessage :String="",
    val loginSuccess: Boolean = false

)
