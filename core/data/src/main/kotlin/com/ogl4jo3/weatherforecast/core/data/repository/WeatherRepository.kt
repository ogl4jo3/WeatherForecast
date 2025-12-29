package com.ogl4jo3.weatherforecast.core.data.repository

import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.Units

interface WeatherRepository {
    suspend fun getCurrentAndHourlyAndWeeklyWeather(
        lat: Double,
        lon: Double,
        units: Units? = null,
        lang: Lang? = null,
    ): Result<CurrentWeatherAndForecastData>

    suspend fun getCurrentWeather(
        lat: Double,
        lon: Double,
        units: Units? = null,
        lang: Lang? = null,
    ): Result<CurrentWeatherData>

    suspend fun getForecast(
        lat: Double,
        lon: Double,
        units: Units? = null,
        lang: Lang? = null,
    ): Result<ForecastData>
}
