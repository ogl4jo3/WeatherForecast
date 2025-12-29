package com.ogl4jo3.weatherforecast.core.network.demo

import JvmUnitTestDemoAssetManager
import com.ogl4jo3.weatherforecast.core.network.model.Exclude
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class DemoWfNetworkDataSourceTest {

    private lateinit var subject: DemoWfNetworkDataSource

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        subject = DemoWfNetworkDataSource(
            ioDispatcher = testDispatcher,
            networkJson = Json { ignoreUnknownKeys = true },
            assets = JvmUnitTestDemoAssetManager,
        )
    }

    @Test
    fun testGetWeatherData() = runTest(testDispatcher) {
        val lat = 33.44
        val lon = -94.04

        val result = subject.getCurrentAndForecastsWeatherData(
            lat = lat,
            lon = lon,
            excludes = null,
            units = null,
            lang = null
        )
        assertNotNull(result)
        assertNotNull(result.getOrNull())
        assertEquals(lat, result.getOrNull()?.lat)
        assertEquals(lon, result.getOrNull()?.lon)
        assertEquals("America/Chicago", result.getOrNull()?.timezone)
    }

    @Test
    fun testGetWeatherData_withExcludes() = runTest(testDispatcher) {
        val lat = 33.44
        val lon = -94.04

        val excludes = listOf(
            Exclude.CURRENT,
            Exclude.MINUTELY,
            Exclude.ALERTS
        )

        val result = subject.getCurrentAndForecastsWeatherData(
            lat = lat,
            lon = lon,
            excludes = excludes,
            units = null,
            lang = null
        )
        assertNotNull(result)
        val weatherData = result.getOrNull()
        assertNotNull(weatherData)
        assertEquals(lat, weatherData.lat)
        assertEquals(lon, weatherData.lon)
        assertEquals("America/Chicago", weatherData.timezone)
        assertEquals(null, weatherData.current)
        assertEquals(null, weatherData.minutely)
        assertEquals(null, weatherData.alerts)
        assertNotNull(weatherData.hourly)
        assertNotNull(weatherData.daily)
    }

    @Test
    fun testGetCurrentWeatherData() = runTest(testDispatcher) {
        val lat = 44.34
        val lon = 10.99

        val result = subject.getCurrentWeatherData(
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
    fun testGetForecastData() = runTest(testDispatcher) {
        val lat = 44.34
        val lon = 10.99

        val result = subject.getForecastData(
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
