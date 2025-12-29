package com.ogl4jo3.weatherforecast

/**
 * This is shared between :app and :benchmarks module to provide configurations type safety.
 */
enum class WfBuildType(val applicationIdSuffix: String? = null) {
    DEBUG(".debug"),
    RELEASE,
}
