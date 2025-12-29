package com.ogl4jo3.weatherforecast.core.network

class HttpException(val code: Int, message: String? = null) : Exception(message)

