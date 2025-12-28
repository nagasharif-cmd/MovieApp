package com.example.movieapp.domain.model

data class CreditsResponse(
    val cast : List<CastDto>
)
data class CastDto(
    val name: String,
    val profile_path : String?
)
