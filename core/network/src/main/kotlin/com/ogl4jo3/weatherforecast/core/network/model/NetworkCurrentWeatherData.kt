package com.ogl4jo3.weatherforecast.core.network.model

import com.ogl4jo3.weatherforecast.core.model.Clouds
import com.ogl4jo3.weatherforecast.core.model.Coord
import com.ogl4jo3.weatherforecast.core.model.CurrentWeatherData
import com.ogl4jo3.weatherforecast.core.model.Precipitation
import com.ogl4jo3.weatherforecast.core.model.WeatherCondition
import com.ogl4jo3.weatherforecast.core.model.WeatherConditionMain
import com.ogl4jo3.weatherforecast.core.model.WeatherMain
import com.ogl4jo3.weatherforecast.core.model.WeatherSys
import com.ogl4jo3.weatherforecast.core.model.Wind
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkCurrentWeatherData(
    @SerialName("coord") val coord: NetworkCoord,
    @SerialName("weather") val weather: List<NetworkCurrentWeatherDescription>,
    @SerialName("base") val base: String,
    @SerialName("main") val main: NetworkCurrentWeatherMain,
    @SerialName("visibility") val visibility: Int,
    @SerialName("wind") val wind: NetworkCurrentWind,
    @SerialName("clouds") val clouds: NetworkCurrentClouds,
    @SerialName("rain") val rain: NetworkCurrentPrecipitation? = null,
    @SerialName("snow") val snow: NetworkCurrentPrecipitation? = null,
    @SerialName("dt") val dt: Long,
    @SerialName("sys") val sys: NetworkCurrentSys,
    @SerialName("timezone") val timezone: Int,
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("cod") val cod: Int
)

@Serializable
data class NetworkCoord(
    @SerialName("lat") val lat: Double,
    @SerialName("lon") val lon: Double
)

@Serializable
data class NetworkCurrentWeatherMain(
    @SerialName("temp") val temp: Double,
    @SerialName("feels_like") val feelsLike: Double,
    @SerialName("temp_min") val tempMin: Double,
    @SerialName("temp_max") val tempMax: Double,
    @SerialName("pressure") val pressure: Int,
    @SerialName("humidity") val humidity: Int,
    @SerialName("sea_level") val seaLevel: Int? = null,
    @SerialName("grnd_level") val grndLevel: Int? = null
)

@Serializable
data class NetworkCurrentWeatherDescription(
    @SerialName("id") val id: Int,
    @SerialName("main") val main: String,
    @SerialName("description") val description: String,
    @SerialName("icon") val icon: String
)

@Serializable
data class NetworkCurrentWind(
    @SerialName("speed") val speed: Double,
    @SerialName("deg") val deg: Int,
    @SerialName("gust") val gust: Double? = null
)

@Serializable
data class NetworkCurrentClouds(
    @SerialName("all") val all: Int
)

@Serializable
data class NetworkCurrentPrecipitation(
    @SerialName("1h") val oneHour: Double? = null
)

@Serializable
data class NetworkCurrentSys(
    @SerialName("type") val type: Int? = null,
    @SerialName("id") val id: Int? = null,
    @SerialName("message") val message: String? = null,
    @SerialName("country") val country: String,
    @SerialName("sunrise") val sunrise: Long,
    @SerialName("sunset") val sunset: Long
)

fun NetworkCurrentWeatherData.asExternalModel(iconBaseUrl: String): CurrentWeatherData = CurrentWeatherData(
    dt = dt,
    coord = coord.asExternalModel(),
    weather = weather.map { it.asExternalModel(iconBaseUrl) },
    base = base,
    main = main.asExternalModel(),
    visibility = visibility,
    wind = wind.asExternalModel(),
    clouds = clouds.asExternalModel(),
    rain = rain?.asExternalModel(),
    snow = snow?.asExternalModel(),
    sys = sys.asExternalModel(),
    timezone = timezone,
    id = id,
    name = name,
    cod = cod
)

fun NetworkCoord.asExternalModel(): Coord = Coord(
    lat = lat,
    lon = lon
)

fun NetworkCurrentWeatherMain.asExternalModel(): WeatherMain = WeatherMain(
    temp = temp,
    feelsLike = feelsLike,
    tempMin = tempMin,
    tempMax = tempMax,
    pressure = pressure,
    humidity = humidity,
    seaLevel = seaLevel,
    groundLevel = grndLevel
)

fun NetworkCurrentWeatherDescription.asExternalModel(iconBaseUrl: String): WeatherCondition = WeatherCondition(
    id = id,
    main = try {
        WeatherConditionMain.valueOf(main)
    } catch (e: Exception) {
        WeatherConditionMain.Unknown
    },
    description = description,
    icon = icon,
    iconUrl = "$iconBaseUrl$icon@2x.png"
)

fun NetworkCurrentWind.asExternalModel(): Wind = Wind(
    speed = speed,
    deg = deg,
    gust = gust
)

fun NetworkCurrentClouds.asExternalModel(): Clouds = Clouds(
    all = all
)

fun NetworkCurrentPrecipitation.asExternalModel(): Precipitation = Precipitation(
    oneHour = oneHour
)

fun NetworkCurrentSys.asExternalModel(): WeatherSys = WeatherSys(
    type = type,
    id = id,
    message = message,
    country = country,
    sunrise = sunrise,
    sunset = sunset
)
