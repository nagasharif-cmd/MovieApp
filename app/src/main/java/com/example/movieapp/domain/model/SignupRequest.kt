package com.example.movieapp.domain.model

data class SignupRequest(
    val name:String,
    val surname:String,
    val emailId:String,
    val password:String
)