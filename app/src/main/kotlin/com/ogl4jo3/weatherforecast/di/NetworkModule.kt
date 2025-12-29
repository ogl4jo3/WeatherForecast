package com.ogl4jo3.weatherforecast.di

import com.ogl4jo3.weatherforecast.BuildConfig
import com.ogl4jo3.weatherforecast.core.network.NetworkConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    fun provideNetworkUrl(): NetworkConfig {
        return DefaultNetworkConfig()
    }
}

class DefaultNetworkConfig : NetworkConfig {
    override val weatherApiBaseUrl: String  = "https://api.openweathermap.org/"
    override val weatherApiKey: String = BuildConfig.OPEN_WEATHER_API_KEY
    override val weatherIconBaseUrl: String = "https://openweathermap.org/img/wn/"
}
