package com.example.movieapp.ui.login

sealed class LoginEvent {
    data class EmailChanged(val value:String): LoginEvent()
    data class PasswordChanged(val value:String): LoginEvent
        ()
    object Submit: LoginEvent()
    object ClearToast: LoginEvent()
}