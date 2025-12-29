package com.ogl4jo3.weatherforecast.core.model

data class CurrentWeatherAndForecastData(
    val lat: Double,
    val lon: Double,
    val timezone: String,
    val timezoneOffset: Int,
    val current: CurrentWeather? = null,
    val minutely: List<MinutelyForecast>? = null,
    val hourly: List<HourlyForecast>? = null,
    val daily: List<DailyForecast>? = null,
    val alerts: List<WeatherAlert>? = null
)

data class CurrentWeather(
    val dt: Long,
    val sunrise: Long? = null,
    val sunset: Long? = null,
    val temp: Double,
    val feelsLike: Double,
    val pressure: Int,
    val humidity: Int,
    val dewPoint: Double,
    val uvi: Double,
    val clouds: Int,
    val visibility: Int,
    val windSpeed: Double,
    val windDeg: Int,
    val windGust: Double? = null,
    val rain1h: Double? = null,
    val snow1h: Double? = null,
    val weather: List<WeatherCondition>
)

data class MinutelyForecast(
    val dt: Long,
    val precipitation: Double
)

data class HourlyForecast(
    val dt: Long,
    val temp: Double,
    val feelsLike: Double,
    val pressure: Int,
    val humidity: Int,
    val dewPoint: Double,
    val uvi: Double,
    val clouds: Int,
    val visibility: Int,
    val windSpeed: Double,
    val windGust: Double? = null,
    val windDeg: Int,
    val pop: Double,
    val rain1h: Double? = null,
    val snow1h: Double? = null,
    val weather: List<WeatherCondition>
)

data class DailyForecast(
    val dt: Long,
    val sunrise: Long? = null,
    val sunset: Long? = null,
    val moonrise: Long? = null,
    val moonset: Long? = null,
    val moonPhase: Double,
    val summary: String? = null,
    val temp: DailyTemperature,
    val feelsLike: DailyFeelsLike,
    val pressure: Int,
    val humidity: Int,
    val dewPoint: Double,
    val windSpeed: Double,
    val windGust: Double? = null,
    val windDeg: Int,
    val clouds: Int,
    val uvi: Double,
    val pop: Double,
    val rain: Double? = null,
    val snow: Double? = null,
    val weather: List<WeatherCondition>
)

data class DailyTemperature(
    val morn: Double,
    val day: Double,
    val eve: Double,
    val night: Double,
    val min: Double,
    val max: Double
)

data class DailyFeelsLike(
    val morn: Double,
    val day: Double,
    val eve: Double,
    val night: Double
)

data class WeatherAlert(
    val senderName: String,
    val event: String,
    val start: Long,
    val end: Long,
    val description: String,
    val tags: List<String>
)
