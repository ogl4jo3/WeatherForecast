package com.ogl4jo3.weatherforecast.core.network.retrofit

import com.ogl4jo3.weatherforecast.core.network.model.NetworkCurrentWeatherData
import com.ogl4jo3.weatherforecast.core.network.model.NetworkForecastData
import com.ogl4jo3.weatherforecast.core.network.model.NetworkCurrentWeatherAndForecastData
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit API declaration for WeatherForecast(OpenWeather) Network API
 */
internal interface RetrofitWfNetworkApi {

    /**
     * To get access to current weather, minute forecast for 1 hour, hourly forecast for 48 hours,
     * daily forecast for 8 days and government weather alerts.
     */
    @GET("data/3.0/onecall")
    suspend fun getCurrentAndForecastsWeatherData(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("exclude") exclude: String? = null,
        @Query("units") units: String? = null,
        @Query("lang") lang: String? = null,
    ): Response<NetworkCurrentWeatherAndForecastData>

    @GET("data/2.5/weather")
    suspend fun getCurrentWeatherData(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String? = null,
        @Query("lang") lang: String? = null,
    ): Response<NetworkCurrentWeatherData>

    @GET("data/2.5/forecast")
    suspend fun getForecastData(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String? = null,
        @Query("lang") lang: String? = null,
    ): Response<NetworkForecastData>

}
