package com.ogl4jo3.weatherforecast.core.testing.repository

import com.ogl4jo3.weatherforecast.core.data.repository.WeatherRepository
import com.ogl4jo3.weatherforecast.core.model.Clouds
import com.ogl4jo3.weatherforecast.core.model.Coord
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastCity
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.model.ForecastItem
import com.ogl4jo3.weatherforecast.core.model.ForecastMain
import com.ogl4jo3.weatherforecast.core.model.ForecastSys
import com.ogl4jo3.weatherforecast.core.model.WeatherCondition
import com.ogl4jo3.weatherforecast.core.model.WeatherConditionMain
import com.ogl4jo3.weatherforecast.core.model.WeatherMain
import com.ogl4jo3.weatherforecast.core.model.WeatherSys
import com.ogl4jo3.weatherforecast.core.model.Wind
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.Units

class TestWeatherRepository : WeatherRepository {
    
    var shouldReturnError = false

    override suspend fun getCurrentAndHourlyAndWeeklyWeather(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherAndForecastData> {
        return Result.failure(Exception("Not implemented"))
    }

    override suspend fun getCurrentWeather(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherData> {
        if (shouldReturnError) {
            return Result.failure(Exception("Fake Error"))
        }
        return Result.success(dummyCurrentWeatherData)
    }

    override suspend fun getForecast(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<ForecastData> {
        if (shouldReturnError) {
            return Result.failure(Exception("Fake Error"))
        }
        return Result.success(dummyForecastData)
    }
    
    companion object {
        val dummyCurrentWeatherData = CurrentWeatherData(
            dt = 1700000000L,
            coord = Coord(25.0, 121.0),
            weather = listOf(
                WeatherCondition(id = 800, main = WeatherConditionMain.Clear, description = "clear sky", icon = "01d", iconUrl = "https://openweathermap.org/img/wn/01d@2x.png")
            ),
            base = "stations",
            main = WeatherMain(temp = 25.0, feelsLike = 26.0, tempMin = 24.0, tempMax = 26.0, pressure = 1013, humidity = 60),
            visibility = 10000,
            wind = Wind(speed = 5.0, deg = 180),
            clouds = Clouds(all = 0),
            sys = WeatherSys(country = "TW", sunrise = 1700000000L, sunset = 1700040000L),
            timezone = 28800,
            id = 1,
            name = "Taipei",
            cod = 200
        )
        
        val dummyForecastData = ForecastData(
            cod = "200",
            message = 0,
            cnt = 1,
            list = listOf(
                ForecastItem(
                    dt = 1700010000L,
                    main = ForecastMain(
                        temp = 24.0, feelsLike = 25.0, tempMin = 23.0, tempMax = 25.0,
                        pressure = 1012, humidity = 65, tempKf = 0.0
                    ),
                    weather = listOf(
                        WeatherCondition(id = 801, main = WeatherConditionMain.Clouds, description = "few clouds", icon = "02d", iconUrl = "https://openweathermap.org/img/wn/02d@2x.png")
                    ),
                    clouds = Clouds(all = 20),
                    wind = Wind(speed = 4.0, deg = 170),
                    pop = 0.0,
                    sys = ForecastSys(pod = "d"),
                    dtTxt = "2023-11-15 12:00:00"
                )
            ),
            city = ForecastCity(
                id = 1, name = "Taipei", coord = Coord(25.0, 121.0),
                country = "TW", population = 100000, timezone = 28800,
                sunrise = 1700000000L, sunset = 1700040000L
            )
        )
    }
}
