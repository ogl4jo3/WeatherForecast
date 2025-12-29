package com.ogl4jo3.weatherforecast.feature.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ogl4jo3.weatherforecast.core.data.repository.CityRepository
import com.ogl4jo3.weatherforecast.core.data.repository.WeatherRepository
import com.ogl4jo3.weatherforecast.core.model.City
import com.ogl4jo3.weatherforecast.core.network.model.Units
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository,
    private val cityRepository: CityRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState

    init {
        loadCities()
    }

    private fun loadCities() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val cities = cityRepository.getCityList()
            _uiState.update { it.copy(cityList = cities, isLoading = false) }

            cities.firstOrNull()?.let { selectCity(it) }
        }
    }

    fun selectCity(city: City) {
        _uiState.update {
            it.copy(
                selectedCity = city,
                isLoading = true,
                error = null,
                isCitySelectionVisible = false
            )
        }
        fetchWeatherData(city)
    }

    private fun fetchWeatherData(city: City) {
        viewModelScope.launch {
            val currentWeatherResult = weatherRepository.getCurrentWeather(
                lat = city.lat, lon = city.lon, units = Units.METRIC
            )

            val forecastResult = weatherRepository.getForecast(
                lat = city.lat, lon = city.lon, units = Units.METRIC
            )

            _uiState.update { state ->
                val error = if (currentWeatherResult.isFailure || forecastResult.isFailure) {
                    WeatherError.LoadFailed
                } else {
                    null
                }

                state.copy(
                    isLoading = false,
                    currentWeather = currentWeatherResult.getOrNull(),
                    hourlyForecast = forecastResult.getOrNull()?.list,
                    error = error
                )
            }
        }
    }

    fun toggleCitySelection() {
        _uiState.update { it.copy(isCitySelectionVisible = !it.isCitySelectionVisible) }
    }
}
