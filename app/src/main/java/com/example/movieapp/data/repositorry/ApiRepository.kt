package com.example.movieapp.data.repositorry

import com.example.movieapp.data.remote.RetrofitInstance
import com.example.movieapp.domain.model.SignupRequest
import com.example.movieapp.domain.model.SignupResponse

class ApiRepository {
    suspend fun signup(request: SignupRequest): SignupResponse {
        return RetrofitInstance.api.signup(request)
    }

    suspend fun getUser(): List<SignupResponse>{
        return RetrofitInstance.api.getUser()
    }
}