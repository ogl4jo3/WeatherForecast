package com.ogl4jo3.weatherforecast.core.data.repository

import com.ogl4jo3.weatherforecast.core.network.demo.DemoWfNetworkDataSource
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class WeatherRepositoryTest {
    private val testScope = TestScope(UnconfinedTestDispatcher())

    private val source = DemoWfNetworkDataSource(
        UnconfinedTestDispatcher(),
        Json { ignoreUnknownKeys = true },
    )
    private lateinit var weatherRepository: WeatherRepository

    @Before
    fun setup() {
        weatherRepository = DefaultWeatherRepository(source)
    }

    @Test
    fun testGetCurrentAndHourlyAndWeeklyWeather() = testScope.runTest {
        val lat = 33.44
        val lon = -94.04

        val result = weatherRepository.getCurrentAndHourlyAndWeeklyWeather(
            lat = lat,
            lon = lon,
            units = null,
            lang = null
        )
        assertNotNull(result)
        assertNotNull(result.getOrNull())
        assertEquals(lat, result.getOrNull()?.lat)
        assertEquals(lon, result.getOrNull()?.lon)
        assertEquals("America/Chicago", result.getOrNull()?.timezone)
        assertEquals(null, result.getOrNull()?.minutely)
        assertEquals(null, result.getOrNull()?.alerts)
    }

    @Test
    fun testGetCurrentWeatherData() = testScope.runTest {
        val lat = 44.34
        val lon = 10.99

        val result = weatherRepository.getCurrentWeather(
            lat = lat,
            lon = lon,
            units = null,
            lang = null
        )
        assertNotNull(result)
        val weatherData = result.getOrNull()
        assertNotNull(weatherData)
        assertEquals(lat, weatherData.coord.lat)
        assertEquals(lon, weatherData.coord.lon)
        assertEquals(3600, weatherData.timezone)
    }

    @Test
    fun testGetForecastData() = testScope.runTest {
        val lat = 44.34
        val lon = 10.99

        val result = weatherRepository.getForecast(
            lat = lat,
            lon = lon,
            units = null,
            lang = null
        )
        assertNotNull(result)
        val forecastData = result.getOrNull()
        assertNotNull(forecastData)
        assertEquals(lat, forecastData.city.coord.lat)
        assertEquals(lon, forecastData.city.coord.lon)
        assertEquals(40, forecastData.list.size)
    }

}
