package com.ogl4jo3.weatherforecast.core.network.model

enum class Exclude(val code: String) {
    CURRENT("current"),
    MINUTELY("minutely"),
    HOURLY("hourly"),
    DAILY("daily"),
    ALERTS("alerts"),
}

enum class Units(val code: String) {
    STANDARD("standard"),
    METRIC("metric"),
    IMPERIAL("imperial"),
}

enum class Lang(val code: String) {
    ENGLISH("en"),
    CHINESE_TRADITIONAL("zh_tw"),
}
