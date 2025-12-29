package com.ogl4jo3.weatherforecast.feature.weather

import com.ogl4jo3.weatherforecast.core.testing.repository.TestCityRepository
import com.ogl4jo3.weatherforecast.core.testing.repository.TestWeatherRepository
import com.ogl4jo3.weatherforecast.core.testing.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var weatherRepository: TestWeatherRepository
    private lateinit var cityRepository: TestCityRepository
    private lateinit var viewModel: WeatherViewModel

    @Before
    fun setup() {
        weatherRepository = TestWeatherRepository()
        cityRepository = TestCityRepository()
        viewModel = WeatherViewModel(weatherRepository, cityRepository)
    }

    @Test
    fun init_loadsCitiesAndSelectsFirstCity() = runTest {
        // Advance time to pass the delay(500) in loadCities
        advanceUntilIdle()

        val state = viewModel.uiState.value
        
        // Assertions
        assertFalse(state.isLoading)
        assertEquals(2, state.cityList.size)
        assertEquals("Taipei", state.selectedCity?.name)
        assertNotNull(state.currentWeather)
        assertNotNull(state.hourlyForecast)
    }

    @Test
    fun selectCity_updatesStateWithNewData() = runTest {
        advanceUntilIdle() // Finish init

        // Select second city
        val city2 = cityRepository.getCityList()[1] // New Taipei
        viewModel.selectCity(city2)
        
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("New Taipei", state.selectedCity?.name)
        assertFalse(state.isCitySelectionVisible)
    }

    @Test
    fun fetchWeather_failure_updatesErrorState() = runTest {
        advanceUntilIdle() // Finish init

        // Set repository to error mode
        weatherRepository.shouldReturnError = true
        
        // Trigger fetch (select city again or new one)
        val city = cityRepository.getCityList()[0]
        viewModel.selectCity(city)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(WeatherError.LoadFailed, state.error)
    }

    @Test
    fun toggleCitySelection_togglesVisibility() = runTest {
        advanceUntilIdle()
        
        // Initial state is false
        assertFalse(viewModel.uiState.value.isCitySelectionVisible)

        // Toggle on
        viewModel.toggleCitySelection()
        assertTrue(viewModel.uiState.value.isCitySelectionVisible)

        // Toggle off
        viewModel.toggleCitySelection()
        assertFalse(viewModel.uiState.value.isCitySelectionVisible)
    }
}
