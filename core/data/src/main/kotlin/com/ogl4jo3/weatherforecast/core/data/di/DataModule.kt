package com.ogl4jo3.weatherforecast.core.data.di

import com.ogl4jo3.weatherforecast.core.data.repository.CityRepository
import com.ogl4jo3.weatherforecast.core.data.repository.DefaultCityRepository
import com.ogl4jo3.weatherforecast.core.data.repository.DefaultWeatherRepository
import com.ogl4jo3.weatherforecast.core.data.repository.WeatherRepository
import com.ogl4jo3.weatherforecast.core.data.util.ConnectivityManagerNetworkMonitor
import com.ogl4jo3.weatherforecast.core.data.util.NetworkMonitor
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    internal abstract fun bindsWeatherRepository(
        weatherRepository: DefaultWeatherRepository,
    ): WeatherRepository

    @Binds
    internal abstract fun bindsCityRepository(
        cityRepository: DefaultCityRepository,
    ): CityRepository

    @Binds
    internal abstract fun bindsNetworkMonitor(
        networkMonitor: ConnectivityManagerNetworkMonitor,
    ): NetworkMonitor
}
