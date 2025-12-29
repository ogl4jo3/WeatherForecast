package com.ogl4jo3.weatherforecast.core.data.repository

import com.ogl4jo3.weatherforecast.core.model.City
import kotlinx.coroutines.delay
import javax.inject.Inject

class DefaultCityRepository @Inject constructor() : CityRepository {
    override suspend fun getCityList(): List<City> {
        delay(500) // Simulate network or database delay
        return listOf(
            City(name = "Taipei", lat = 25.0330, lon = 121.5654),
            City(name = "New Taipei", lat = 25.0120, lon = 121.4657),
            City(name = "Taichung", lat = 24.1477, lon = 120.6736),
            City(name = "Kaohsiung", lat = 22.6273, lon = 120.3014)
        )
    }
}
