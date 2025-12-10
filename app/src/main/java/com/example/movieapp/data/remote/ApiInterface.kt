package com.example.movieapp.data.remote

import com.example.movieapp.domain.model.SignupRequest
import com.example.movieapp.domain.model.SignupResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiInterface {
    @POST("signup/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): SignupResponse

    @GET("signup/signup")
    suspend fun getUser(): List<SignupResponse>
}