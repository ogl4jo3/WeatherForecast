package com.ogl4jo3.weatherforecast.core.model

data class WeatherCondition(
    val id: Int,
    val main: WeatherConditionMain,
    val description: String,
    val icon: String,
    val iconUrl: String
)

enum class WeatherConditionMain {
    Thunderstorm,
    Drizzle,
    Rain,
    Snow,
    Mist,
    Smoke,
    Haze,
    Dust,
    Fog,
    Sand,
    Ash,
    Squall,
    Tornado,
    Clear,
    Clouds,
    Unknown
}
