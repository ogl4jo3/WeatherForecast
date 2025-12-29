package com.ogl4jo3.weatherforecast.feature.weather

import com.ogl4jo3.weatherforecast.core.model.City
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastItem

data class WeatherUiState(
    val selectedCity: City? = null,
    val cityList: List<City> = emptyList(),
    val currentWeather: CurrentWeatherData? = null,
    val hourlyForecast: List<ForecastItem>? = null,
    val isLoading: Boolean = false,
    val error: WeatherError? = null,
    val isCitySelectionVisible: Boolean = false
)

enum class WeatherError {
    LoadFailed,
    NetworkError,
    Unknown
}
