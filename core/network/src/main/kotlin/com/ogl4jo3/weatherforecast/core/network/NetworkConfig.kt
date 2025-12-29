package com.ogl4jo3.weatherforecast.core.network

interface NetworkConfig {
    val weatherApiBaseUrl: String
    val weatherApiKey: String
    val weatherIconBaseUrl: String
}
