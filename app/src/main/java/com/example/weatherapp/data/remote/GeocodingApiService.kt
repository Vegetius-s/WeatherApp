package com.example.weatherapp.data.remote

import com.example.weatherapp.data.model.GeocodingResponseDto
import retrofit2.http.Query
import retrofit2.http.GET

interface GeocodingApiService {
    @GET("v1/search")
    suspend fun getGeocodingData(
        @Query("name") name: String,
        @Query("count") count: Int = 10,
        @Query("language") language: String = "en",
        @Query("format") format: String = "json"
    ): GeocodingResponseDto
}