package com.ogl4jo3.weatherforecast.core.model

data class CurrentWeatherData(
    val dt: Long,
    val coord: Coord,
    val weather: List<WeatherCondition>,
    val base: String,
    val main: WeatherMain,
    val visibility: Int,
    val wind: Wind,
    val clouds: Clouds,
    val rain: Precipitation? = null,
    val snow: Precipitation? = null,
    val sys: WeatherSys,
    val timezone: Int,
    val id: Int,
    val name: String,
    val cod: Int
)

data class Coord(
    val lat: Double,
    val lon: Double
)

data class WeatherMain(
    val temp: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax: Double,
    val pressure: Int,
    val humidity: Int,
    val seaLevel: Int? = null,
    val groundLevel: Int? = null
)

data class Wind(
    val speed: Double,
    val deg: Int,
    val gust: Double? = null
)

data class Clouds(
    val all: Int
)

data class Precipitation(
    val oneHour: Double? = null
)

data class WeatherSys(
    val type: Int? = null,
    val id: Int? = null,
    val message: String? = null,
    val country: String,
    val sunrise: Long,
    val sunset: Long
)
