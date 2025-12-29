package com.ogl4jo3.weatherforecast.core.network.demo

import JvmUnitTestDemoAssetManager
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.network.Dispatcher
import com.ogl4jo3.weatherforecast.core.network.WfDispatchers
import com.ogl4jo3.weatherforecast.core.network.WfNetworkDataSource
import com.ogl4jo3.weatherforecast.core.network.model.Exclude
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.NetworkCurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.network.model.NetworkCurrentWeatherData
import com.ogl4jo3.weatherforecast.core.network.model.NetworkForecastData
import com.ogl4jo3.weatherforecast.core.network.model.Units
import com.ogl4jo3.weatherforecast.core.network.model.asExternalModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromStream
import javax.inject.Inject

/**
 * [WfNetworkDataSource] implementation that provides static weather data from local assets.
 */
@OptIn(ExperimentalSerializationApi::class)
class DemoWfNetworkDataSource @Inject constructor(
    @Dispatcher(WfDispatchers.IO) private val ioDispatcher: CoroutineDispatcher,
    private val networkJson: Json,
    private val assets: DemoAssetManager = JvmUnitTestDemoAssetManager,
) : WfNetworkDataSource {

    override suspend fun getCurrentAndForecastsWeatherData(
        lat: Double,
        lon: Double,
        excludes: List<Exclude>?,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherAndForecastData> = withContext(ioDispatcher) {
        val networkCurrentWeatherAndForecastData: NetworkCurrentWeatherAndForecastData =
            assets.open(CURRENT_WEATHER_AND_FORECAST_ASSET)
                .use(networkJson::decodeFromStream)

        val finalWeatherData =
            excludes?.fold(networkCurrentWeatherAndForecastData) { acc, exclude ->
                when (exclude) {
                    Exclude.CURRENT -> acc.copy(current = null)
                    Exclude.MINUTELY -> acc.copy(minutely = null)
                    Exclude.HOURLY -> acc.copy(hourly = null)
                    Exclude.DAILY -> acc.copy(daily = null)
                    Exclude.ALERTS -> acc.copy(alerts = null)
                }
            } ?: networkCurrentWeatherAndForecastData

        Result.success(finalWeatherData.asExternalModel("https://openweathermap.org/img/wn/"))
    }

    override suspend fun getCurrentWeatherData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherData> = withContext(ioDispatcher) {
        val networkCurrentWeatherData: NetworkCurrentWeatherData =
            assets.open(CURRENT_WEATHER_ASSET)
                .use(networkJson::decodeFromStream)

        Result.success(networkCurrentWeatherData.asExternalModel("https://openweathermap.org/img/wn/"))
    }

    override suspend fun getForecastData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<ForecastData> = withContext(ioDispatcher) {
        val networkForecastData: NetworkForecastData =
            assets.open(FORECAST_ASSET)
                .use(networkJson::decodeFromStream)

        Result.success(networkForecastData.asExternalModel("https://openweathermap.org/img/wn/"))
    }

    companion object {
        private const val CURRENT_WEATHER_AND_FORECAST_ASSET = "current_weather_and_forecast.json"
        private const val CURRENT_WEATHER_ASSET = "current_weather.json"
        private const val FORECAST_ASSET = "forecast.json"
    }
}
