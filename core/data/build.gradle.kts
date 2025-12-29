plugins {
    alias(libs.plugins.weatherforecast.android.library)
    alias(libs.plugins.weatherforecast.android.library.jacoco)
    alias(libs.plugins.weatherforecast.hilt)
    id("kotlinx-serialization")
}

android {
    namespace = "com.ogl4jo3.weatherforecast.core.data"
    testOptions.unitTests.isIncludeAndroidResources = true
}

dependencies {
    api(projects.core.common)
    api(projects.core.network)

    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.kotlinx.serialization.json)
    testImplementation(projects.core.testing)
}
