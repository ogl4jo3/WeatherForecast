package com.ogl4jo3.weatherforecast.core.model

data class ForecastData(
    val cod: String,
    val message: Int,
    val cnt: Int,
    val list: List<ForecastItem>,
    val city: ForecastCity
)

data class ForecastItem(
    val dt: Long,
    val main: ForecastMain,
    val weather: List<WeatherCondition>,
    val clouds: Clouds,
    val wind: Wind,
    val visibility: Int? = null,
    val pop: Double,
    val rain: ForecastPrecipitation? = null,
    val snow: ForecastPrecipitation? = null,
    val sys: ForecastSys,
    val dtTxt: String
)

data class ForecastMain(
    val temp: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax: Double,
    val pressure: Int,
    val seaLevel: Int? = null,
    val groundLevel: Int? = null,
    val humidity: Int,
    val tempKf: Double
)

data class ForecastPrecipitation(
    val threeHour: Double
)

data class ForecastSys(
    val pod: String
)

data class ForecastCity(
    val id: Int,
    val name: String,
    val coord: Coord,
    val country: String,
    val population: Int,
    val timezone: Int,
    val sunrise: Long,
    val sunset: Long
)
