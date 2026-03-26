package com.example.api7yserviciosweb.model

import kotlinx.serialization.Serializable

@Serializable
data class DogResponse(
    val message: List<String>,
    val status: String
)
