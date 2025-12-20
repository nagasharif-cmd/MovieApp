package com.example.movieapp.data.remote

import com.example.movieapp.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

class TmdbInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer ${BuildConfig.TMDB_AUTH}")
            .addHeader("accept", "application/json")
            .build()

        return chain.proceed(request)
    }
}
