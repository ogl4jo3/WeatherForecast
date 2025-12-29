package com.ogl4jo3.weatherforecast.core.network.model

import com.ogl4jo3.weatherforecast.core.model.CurrentWeather
import com.ogl4jo3.weatherforecast.core.model.DailyFeelsLike
import com.ogl4jo3.weatherforecast.core.model.DailyForecast
import com.ogl4jo3.weatherforecast.core.model.DailyTemperature
import com.ogl4jo3.weatherforecast.core.model.HourlyForecast
import com.ogl4jo3.weatherforecast.core.model.MinutelyForecast
import com.ogl4jo3.weatherforecast.core.model.WeatherAlert
import com.ogl4jo3.weatherforecast.core.model.WeatherCondition
import com.ogl4jo3.weatherforecast.core.model.WeatherConditionMain
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherAndForecastData
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkCurrentWeatherAndForecastData(
    @SerialName("lat") val lat: Double,
    @SerialName("lon") val lon: Double,
    @SerialName("timezone") val timezone: String,
    @SerialName("timezone_offset") val timezoneOffset: Int,
    @SerialName("current") val current: NetworkCurrentWeather? = null,
    @SerialName("minutely") val minutely: List<NetworkMinutelyForecast>? = null,
    @SerialName("hourly") val hourly: List<NetworkHourlyForecast>? = null,
    @SerialName("daily") val daily: List<NetworkDailyForecast>? = null,
    @SerialName("alerts") val alerts: List<NetworkWeatherAlert>? = null
)

@Serializable
data class NetworkCurrentWeather(
    @SerialName("dt") val dt: Long,
    @SerialName("sunrise") val sunrise: Long? = null,
    @SerialName("sunset") val sunset: Long? = null,
    @SerialName("temp") val temp: Double,
    @SerialName("feels_like") val feelsLike: Double,
    @SerialName("pressure") val pressure: Int,
    @SerialName("humidity") val humidity: Int,
    @SerialName("dew_point") val dewPoint: Double,
    @SerialName("uvi") val uvi: Double,
    @SerialName("clouds") val clouds: Int,
    @SerialName("visibility") val visibility: Int,
    @SerialName("wind_speed") val windSpeed: Double,
    @SerialName("wind_deg") val windDeg: Int,
    @SerialName("wind_gust") val windGust: Double? = null,
    @SerialName("rain") val rain: NetworkPrecipitation? = null,
    @SerialName("snow") val snow: NetworkPrecipitation? = null,
    @SerialName("weather") val weather: List<NetworkWeatherDescription>
)

@Serializable
data class NetworkMinutelyForecast(
    @SerialName("dt") val dt: Long,
    @SerialName("precipitation") val precipitation: Double
)

@Serializable
data class NetworkHourlyForecast(
    @SerialName("dt") val dt: Long,
    @SerialName("temp") val temp: Double,
    @SerialName("feels_like") val feelsLike: Double,
    @SerialName("pressure") val pressure: Int,
    @SerialName("humidity") val humidity: Int,
    @SerialName("dew_point") val dewPoint: Double,
    @SerialName("uvi") val uvi: Double,
    @SerialName("clouds") val clouds: Int,
    @SerialName("visibility") val visibility: Int,
    @SerialName("wind_speed") val windSpeed: Double,
    @SerialName("wind_gust") val windGust: Double? = null,
    @SerialName("wind_deg") val windDeg: Int,
    @SerialName("pop") val pop: Double,
    @SerialName("rain") val rain: NetworkPrecipitation? = null,
    @SerialName("snow") val snow: NetworkPrecipitation? = null,
    @SerialName("weather") val weather: List<NetworkWeatherDescription>
)

@Serializable
data class NetworkDailyForecast(
    @SerialName("dt") val dt: Long,
    @SerialName("sunrise") val sunrise: Long? = null,
    @SerialName("sunset") val sunset: Long? = null,
    @SerialName("moonrise") val moonrise: Long? = null,
    @SerialName("moonset") val moonset: Long? = null,
    @SerialName("moon_phase") val moonPhase: Double,
    @SerialName("summary") val summary: String? = null,
    @SerialName("temp") val temp: NetworkDailyTemp,
    @SerialName("feels_like") val feelsLike: NetworkDailyFeelsLike,
    @SerialName("pressure") val pressure: Int,
    @SerialName("humidity") val humidity: Int,
    @SerialName("dew_point") val dewPoint: Double,
    @SerialName("wind_speed") val windSpeed: Double,
    @SerialName("wind_gust") val windGust: Double? = null,
    @SerialName("wind_deg") val windDeg: Int,
    @SerialName("clouds") val clouds: Int,
    @SerialName("uvi") val uvi: Double,
    @SerialName("pop") val pop: Double,
    @SerialName("rain") val rain: Double? = null,
    @SerialName("snow") val snow: Double? = null,
    @SerialName("weather") val weather: List<NetworkWeatherDescription>
)

@Serializable
data class NetworkDailyTemp(
    @SerialName("morn") val morn: Double,
    @SerialName("day") val day: Double,
    @SerialName("eve") val eve: Double,
    @SerialName("night") val night: Double,
    @SerialName("min") val min: Double,
    @SerialName("max") val max: Double
)

@Serializable
data class NetworkDailyFeelsLike(
    @SerialName("morn") val morn: Double,
    @SerialName("day") val day: Double,
    @SerialName("eve") val eve: Double,
    @SerialName("night") val night: Double
)

@Serializable
data class NetworkWeatherDescription(
    @SerialName("id") val id: Int,
    @SerialName("main") val main: String,
    @SerialName("description") val description: String,
    @SerialName("icon") val icon: String
)

@Serializable
data class NetworkPrecipitation(
    @SerialName("1h") val oneHour: Double
)

@Serializable
data class NetworkWeatherAlert(
    @SerialName("sender_name") val senderName: String,
    @SerialName("event") val event: String,
    @SerialName("start") val start: Long,
    @SerialName("end") val end: Long,
    @SerialName("description") val description: String,
    @SerialName("tags") val tags: List<String>
)

fun NetworkCurrentWeatherAndForecastData.asExternalModel(iconBaseUrl: String): CurrentWeatherAndForecastData = CurrentWeatherAndForecastData(
    lat = lat,
    lon = lon,
    timezone = timezone,
    timezoneOffset = timezoneOffset,
    current = current?.asExternalModel(iconBaseUrl),
    minutely = minutely?.map { it.asExternalModel() },
    hourly = hourly?.map { it.asExternalModel(iconBaseUrl) },
    daily = daily?.map { it.asExternalModel(iconBaseUrl) },
    alerts = alerts?.map { it.asExternalModel() }
)

fun NetworkCurrentWeather.asExternalModel(iconBaseUrl: String): CurrentWeather = CurrentWeather(
    dt = dt,
    sunrise = sunrise,
    sunset = sunset,
    temp = temp,
    feelsLike = feelsLike,
    pressure = pressure,
    humidity = humidity,
    dewPoint = dewPoint,
    uvi = uvi,
    clouds = clouds,
    visibility = visibility,
    windSpeed = windSpeed,
    windDeg = windDeg,
    windGust = windGust,
    rain1h = rain?.oneHour,
    snow1h = snow?.oneHour,
    weather = weather.map { it.asExternalModel(iconBaseUrl) }
)

fun NetworkMinutelyForecast.asExternalModel(): MinutelyForecast = MinutelyForecast(
    dt = dt,
    precipitation = precipitation
)

fun NetworkHourlyForecast.asExternalModel(iconBaseUrl: String): HourlyForecast = HourlyForecast(
    dt = dt,
    temp = temp,
    feelsLike = feelsLike,
    pressure = pressure,
    humidity = humidity,
    dewPoint = dewPoint,
    uvi = uvi,
    clouds = clouds,
    visibility = visibility,
    windSpeed = windSpeed,
    windGust = windGust,
    windDeg = windDeg,
    pop = pop,
    rain1h = rain?.oneHour,
    snow1h = snow?.oneHour,
    weather = weather.map { it.asExternalModel(iconBaseUrl) }
)

fun NetworkDailyForecast.asExternalModel(iconBaseUrl: String): DailyForecast = DailyForecast(
    dt = dt,
    sunrise = sunrise,
    sunset = sunset,
    moonrise = moonrise,
    moonset = moonset,
    moonPhase = moonPhase,
    summary = summary,
    temp = temp.asExternalModel(),
    feelsLike = feelsLike.asExternalModel(),
    pressure = pressure,
    humidity = humidity,
    dewPoint = dewPoint,
    windSpeed = windSpeed,
    windGust = windGust,
    windDeg = windDeg,
    clouds = clouds,
    uvi = uvi,
    pop = pop,
    rain = rain,
    snow = snow,
    weather = weather.map { it.asExternalModel(iconBaseUrl) }
)

fun NetworkDailyTemp.asExternalModel(): DailyTemperature = DailyTemperature(
    morn = morn,
    day = day,
    eve = eve,
    night = night,
    min = min,
    max = max
)

fun NetworkDailyFeelsLike.asExternalModel(): DailyFeelsLike = DailyFeelsLike(
    morn = morn,
    day = day,
    eve = eve,
    night = night
)

fun NetworkWeatherDescription.asExternalModel(iconBaseUrl: String): WeatherCondition = WeatherCondition(
    id = id,
    main = try {
        WeatherConditionMain.valueOf(main)
    } catch (e: Exception) {
        e.printStackTrace()
        WeatherConditionMain.Unknown
    },
    description = description,
    icon = icon,
    iconUrl = "$iconBaseUrl$icon@2x.png"
)

fun NetworkWeatherAlert.asExternalModel(): WeatherAlert = WeatherAlert(
    senderName = senderName,
    event = event,
    start = start,
    end = end,
    description = description,
    tags = tags
)

