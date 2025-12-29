package com.ogl4jo3.weatherforecast.core.network.retrofit

import android.util.Log
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.network.HttpException
import com.ogl4jo3.weatherforecast.core.network.NetworkConfig
import com.ogl4jo3.weatherforecast.core.network.WfNetworkDataSource
import com.ogl4jo3.weatherforecast.core.network.model.Exclude
import com.ogl4jo3.weatherforecast.core.network.model.Lang
import com.ogl4jo3.weatherforecast.core.network.model.Units
import com.ogl4jo3.weatherforecast.core.network.model.asExternalModel
import retrofit2.Retrofit
import javax.inject.Inject

/**
 * [Retrofit] backed [WfNetworkDataSource]
 */
internal class RetrofitWfNetworkDataSource @Inject constructor(
    private val networkConfig: NetworkConfig,
    private val networkApi: RetrofitWfNetworkApi,
) : WfNetworkDataSource {
    override suspend fun getCurrentAndForecastsWeatherData(
        lat: Double,
        lon: Double,
        excludes: List<Exclude>?,
        units: Units?,
        lang: Lang?,
    ): Result<CurrentWeatherAndForecastData> = safeApiCall(
        tag = "getCurrentAndForecastsWeatherData",
        apiCall = {
            networkApi.getCurrentAndForecastsWeatherData(
                lat = lat,
                lon = lon,
                apiKey = networkConfig.weatherApiKey,
                exclude = excludes?.joinToString(",").takeIf { !excludes.isNullOrEmpty() },
                units = units?.code,
                lang = lang?.code,
            )
        },
        mapper = { it.asExternalModel(networkConfig.weatherIconBaseUrl) }
    )

    override suspend fun getCurrentWeatherData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<CurrentWeatherData> = safeApiCall(
        tag = "getCurrentWeatherData",
        apiCall = {
            networkApi.getCurrentWeatherData(
                lat = lat,
                lon = lon,
                apiKey = networkConfig.weatherApiKey,
                units = units?.code,
                lang = lang?.code,
            )
        },
        mapper = { it.asExternalModel(networkConfig.weatherIconBaseUrl) }
    )

    override suspend fun getForecastData(
        lat: Double,
        lon: Double,
        units: Units?,
        lang: Lang?
    ): Result<ForecastData> = safeApiCall(
        tag = "getForecastData",
        apiCall = {
            networkApi.getForecastData(
                lat = lat,
                lon = lon,
                apiKey = networkConfig.weatherApiKey,
                units = units?.code,
                lang = lang?.code,
            )
        },
        mapper = { it.asExternalModel(networkConfig.weatherIconBaseUrl) }
    )

    private suspend fun <T, R> safeApiCall(
        tag: String,
        apiCall: suspend () -> retrofit2.Response<T>,
        mapper: (T) -> R
    ): Result<R> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(mapper(body))
                } else {
                    Result.failure(Exception("Response body is null"))
                }
            } else {
                Result.failure(HttpException(response.code(), response.errorBody()?.string()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }.apply {
            if (isFailure) {
                Log.d(TAG, "$tag failed, exception: ${this.exceptionOrNull()}")
            }
        }
    }

    companion object {
        private const val TAG = "RetrofitWfNetworkDataSource"
    }
}
