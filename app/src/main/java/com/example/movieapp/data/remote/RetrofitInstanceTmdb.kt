package com.example.movieapp.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstanceTmdb {

    private val okHttp = OkHttpClient.Builder()
        .addInterceptor(TmdbInterceptor())
            .build()


    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.themoviedb.org/3/")
        .client(okHttp)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: TmdbApi = retrofit.create(TmdbApi::class.java)
}