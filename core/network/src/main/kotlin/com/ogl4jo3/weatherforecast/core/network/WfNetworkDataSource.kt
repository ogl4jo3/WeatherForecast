package com.ogl4jo3.weatherforecast.core.network

import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.network.model.Exclude
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.Units

/**
 * Interface representing network calls to the WeatherForecast backend
 */
interface WfNetworkDataSource {
    suspend fun getCurrentAndForecastsWeatherData(
        lat: Double,
        lon: Double,
        excludes: List<Exclude>?,
        units: Units?,
        lang: Lang?,
    ): Result<CurrentWeatherAndForecastData>

    suspend fun getCurrentWeatherData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?,
    ): Result<CurrentWeatherData>

    suspend fun getForecastData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?,
    ): Result<ForecastData>
}
