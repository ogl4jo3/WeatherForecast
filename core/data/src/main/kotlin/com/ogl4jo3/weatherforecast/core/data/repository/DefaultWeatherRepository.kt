package com.ogl4jo3.weatherforecast.core.data.repository

import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.network.WfNetworkDataSource
import com.ogl4jo3.weatherforecast.core.network.model.Exclude
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.Units
import javax.inject.Inject

internal class DefaultWeatherRepository @Inject constructor(
    private val wfNetworkDataSource: WfNetworkDataSource,
) : WeatherRepository {
    override suspend fun getCurrentAndHourlyAndWeeklyWeather(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherAndForecastData> {
        return wfNetworkDataSource.getCurrentAndForecastsWeatherData(
            lat = lat,
            lon = lon,
            excludes = listOf(Exclude.MINUTELY, Exclude.ALERTS),
            units = units,
            lang = lang
        )
    }

    override suspend fun getCurrentWeather(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherData> {
        return wfNetworkDataSource.getCurrentWeatherData(
            lat = lat,
            lon = lon,
            units = units,
            lang = lang
        )
    }

    override suspend fun getForecast(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<ForecastData> {
        return wfNetworkDataSource.getForecastData(
            lat = lat,
            lon = lon,
            units = units,
            lang = lang
        )
    }
}
