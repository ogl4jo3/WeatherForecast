package com.ogl4jo3.weatherforecast.core.network.model

import com.ogl4jo3.weatherforecast.core.model.Clouds
import com.ogl4jo3.weatherforecast.core.model.ForecastCity
import com.ogl4jo3.weatherforecast.core.model.ForecastData
import com.ogl4jo3.weatherforecast.core.model.ForecastItem
import com.ogl4jo3.weatherforecast.core.model.ForecastMain
import com.ogl4jo3.weatherforecast.core.model.ForecastPrecipitation
import com.ogl4jo3.weatherforecast.core.model.ForecastSys
import com.ogl4jo3.weatherforecast.core.model.WeatherCondition
import com.ogl4jo3.weatherforecast.core.model.WeatherConditionMain
import com.ogl4jo3.weatherforecast.core.model.Wind
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkForecastData(
    @SerialName("cod") val cod: String,
    @SerialName("message") val message: Int,
    @SerialName("cnt") val cnt: Int,
    @SerialName("list") val list: List<NetworkForecastItem>,
    @SerialName("city") val city: NetworkForecastCity
)

@Serializable
data class NetworkForecastItem(
    @SerialName("dt") val dt: Long,
    @SerialName("main") val main: NetworkForecastMain,
    @SerialName("weather") val weather: List<NetworkForecastWeatherDescription>,
    @SerialName("clouds") val clouds: NetworkForecastClouds,
    @SerialName("wind") val wind: NetworkForecastWind,
    @SerialName("visibility") val visibility: Int? = null,
    @SerialName("pop") val pop: Double,
    @SerialName("rain") val rain: NetworkForecastPrecipitation? = null,
    @SerialName("snow") val snow: NetworkForecastPrecipitation? = null,
    @SerialName("sys") val sys: NetworkForecastSys,
    @SerialName("dt_txt") val dtTxt: String
)

@Serializable
data class NetworkForecastMain(
    @SerialName("temp") val temp: Double,
    @SerialName("feels_like") val feelsLike: Double,
    @SerialName("temp_min") val tempMin: Double,
    @SerialName("temp_max") val tempMax: Double,
    @SerialName("pressure") val pressure: Int,
    @SerialName("sea_level") val seaLevel: Int? = null,
    @SerialName("grnd_level") val grndLevel: Int? = null,
    @SerialName("humidity") val humidity: Int,
    @SerialName("temp_kf") val tempKf: Double
)

@Serializable
data class NetworkForecastWeatherDescription(
    @SerialName("id") val id: Int,
    @SerialName("main") val main: String,
    @SerialName("description") val description: String,
    @SerialName("icon") val icon: String
)

@Serializable
data class NetworkForecastClouds(
    @SerialName("all") val all: Int
)

@Serializable
data class NetworkForecastWind(
    @SerialName("speed") val speed: Double,
    @SerialName("deg") val deg: Int,
    @SerialName("gust") val gust: Double? = null
)

@Serializable
data class NetworkForecastPrecipitation(
    @SerialName("3h") val threeHour: Double
)

@Serializable
data class NetworkForecastSys(
    @SerialName("pod") val pod: String
)

@Serializable
data class NetworkForecastCity(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("coord") val coord: NetworkCoord,
    @SerialName("country") val country: String,
    @SerialName("population") val population: Int,
    @SerialName("timezone") val timezone: Int,
    @SerialName("sunrise") val sunrise: Long,
    @SerialName("sunset") val sunset: Long
)

fun NetworkForecastData.asExternalModel(iconBaseUrl: String): ForecastData = ForecastData(
    cod = cod,
    message = message,
    cnt = cnt,
    list = list.map { it.asExternalModel(iconBaseUrl) },
    city = city.asExternalModel()
)

fun NetworkForecastItem.asExternalModel(iconBaseUrl: String): ForecastItem = ForecastItem(
    dt = dt,
    main = main.asExternalModel(),
    weather = weather.map { it.asExternalModel(iconBaseUrl) },
    clouds = clouds.asExternalModel(),
    wind = wind.asExternalModel(),
    visibility = visibility,
    pop = pop,
    rain = rain?.asExternalModel(),
    snow = snow?.asExternalModel(),
    sys = sys.asExternalModel(),
    dtTxt = dtTxt
)

fun NetworkForecastMain.asExternalModel(): ForecastMain = ForecastMain(
    temp = temp,
    feelsLike = feelsLike,
    tempMin = tempMin,
    tempMax = tempMax,
    pressure = pressure,
    seaLevel = seaLevel,
    groundLevel = grndLevel,
    humidity = humidity,
    tempKf = tempKf
)

fun NetworkForecastWeatherDescription.asExternalModel(iconBaseUrl: String): WeatherCondition = WeatherCondition(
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

fun NetworkForecastClouds.asExternalModel(): Clouds = Clouds(
    all = all
)

fun NetworkForecastWind.asExternalModel(): Wind = Wind(
    speed = speed,
    deg = deg,
    gust = gust
)

fun NetworkForecastPrecipitation.asExternalModel(): ForecastPrecipitation = ForecastPrecipitation(
    threeHour = threeHour
)

fun NetworkForecastSys.asExternalModel(): ForecastSys = ForecastSys(
    pod = pod
)

fun NetworkForecastCity.asExternalModel(): ForecastCity = ForecastCity(
    id = id,
    name = name,
    coord = coord.asExternalModel(), // Reuse from NetworkCurrentWeatherData if shared, otherwise define
    country = country,
    population = population,
    timezone = timezone,
    sunrise = sunrise,
    sunset = sunset
)
