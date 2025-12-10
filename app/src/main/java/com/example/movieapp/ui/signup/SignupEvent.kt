package com.example.movieapp.ui.signup

sealed class SignupEvent {
    data class NameChanged(val value:String):SignupEvent()
    data class SurnameChanged(val value:String):SignupEvent()
    data class EmailChanged(val value:String):SignupEvent()
    data class PasswordChanged(val value:String):SignupEvent()
    data class ConfirmPasswordChanged(val value:String):SignupEvent()

    object Submit: SignupEvent()
    object ClearToast: SignupEvent()

}