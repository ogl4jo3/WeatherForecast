package com.ogl4jo3.weatherforecast.core.testing.repository

import com.ogl4jo3.weatherforecast.core.data.repository.CityRepository
import com.ogl4jo3.weatherforecast.core.model.City

class TestCityRepository : CityRepository {
    
    // Using a simple list for now, but could use MutableStateFlow if reactive updates were needed
    private val cities = listOf(
        City(name = "Taipei", lat = 25.0330, lon = 121.5654),
        City(name = "New Taipei", lat = 25.0120, lon = 121.4657)
    )

    override suspend fun getCityList(): List<City> {
        return cities
    }
}
