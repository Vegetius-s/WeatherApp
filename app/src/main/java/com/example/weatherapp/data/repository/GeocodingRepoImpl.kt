package com.example.weatherapp.data.repository

import android.util.Log
import com.example.weatherapp.data.model.toDomain
import com.example.weatherapp.data.remote.GeocodingApiService
import com.example.weatherapp.domain.model.GeocodingData
import com.example.weatherapp.domain.repository.GeocodingRepository

class GeocodingRepoImpl(
    private val api: GeocodingApiService
) : GeocodingRepository {
    override suspend fun getGeocodingData(name: String): Result<GeocodingData> {
        return try {
            val dto = api.getGeocodingData(name)
            Log.d("GeocodingRepoImpl", "getGeocodingData: $dto")
            return Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}