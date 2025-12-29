package com.ogl4jo3.weatherforecast.core.data.repository

import com.ogl4jo3.weatherforecast.core.model.City

interface CityRepository {
    suspend fun getCityList(): List<City>
}
