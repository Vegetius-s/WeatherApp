package com.example.weatherapp.di

import com.example.weatherapp.data.remote.GeocodingApiService
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.data.repository.GeocodingRepoImpl
import com.example.weatherapp.data.repository.WeatherRepoImpl
import com.example.weatherapp.domain.usecase.GeocodingUseCase
import com.example.weatherapp.domain.usecase.WeatherUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class WeatherRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeocodingRetrofit

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    @WeatherRetrofit
    fun provideWeatherRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    @GeocodingRetrofit
    fun provideGeocodingRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://geocoding-api.open-meteo.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideWeatherApiService(@WeatherRetrofit retrofit: Retrofit): WeatherApiService {
        return retrofit.create(WeatherApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideGeocodingApiService(@GeocodingRetrofit retrofit: Retrofit): GeocodingApiService {
        return retrofit.create(GeocodingApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideWeatherRepoImpl(weatherApiService: WeatherApiService): WeatherRepoImpl {
        return WeatherRepoImpl(weatherApiService)
    }

    @Provides
    @Singleton
    fun provideWeatherUseCase(weatherRepoImpl: WeatherRepoImpl): WeatherUseCase {
        return WeatherUseCase(weatherRepoImpl)
    }

    @Provides
    @Singleton
    fun provideGeocodingRepoImpl(geocodingApiService: GeocodingApiService): GeocodingRepoImpl {
        return GeocodingRepoImpl(geocodingApiService)
    }

    @Provides
    @Singleton
    fun provideGeocodingUseCase(geocodingRepoImpl: GeocodingRepoImpl): GeocodingUseCase {
        return GeocodingUseCase(geocodingRepoImpl)
    }
}