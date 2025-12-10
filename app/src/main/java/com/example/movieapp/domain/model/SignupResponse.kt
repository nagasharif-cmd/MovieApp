package com.example.movieapp.domain.model

data class SignupResponse(
val success : Boolean,
val token: String?,
val message:String,
val id: String,
val name: String,
val surname: String,
val emailId: String,
val password: String
)