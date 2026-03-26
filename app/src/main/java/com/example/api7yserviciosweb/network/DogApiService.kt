package com.example.api7yserviciosweb.network

import com.example.api7yserviciosweb.model.DogResponse
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://api.thecatapi.com/v1/"

private val json = Json { ignoreUnknownKeys = true }

private val retrofit = Retrofit.Builder()
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

interface CatApiService {
    @GET("images/search?limit=10")
    suspend fun getPhotos(): List<CatPhoto>
}

@kotlinx.serialization.Serializable
data class CatPhoto(
    val id: String,
    val url: String,
    val width: Int,
    val height: Int
)

object CatApi {
    val retrofitService: CatApiService by lazy {
        retrofit.create(CatApiService::class.java)
    }
}
