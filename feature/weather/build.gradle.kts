plugins {
    alias(libs.plugins.weatherforecast.android.feature)
    alias(libs.plugins.weatherforecast.android.library.compose)
    alias(libs.plugins.weatherforecast.android.library.jacoco)
}

android {
    namespace = "com.ogl4jo3.weatherforecast.feature.weather"
}

dependencies {
    implementation(projects.core.data)

    implementation(libs.coil.kt.compose)

    testImplementation(projects.core.testing)
    testImplementation(libs.robolectric)

    androidTestImplementation(projects.core.testing)
}
