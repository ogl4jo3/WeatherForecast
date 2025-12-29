plugins {
    alias(libs.plugins.weatherforecast.android.library)
    alias(libs.plugins.weatherforecast.android.library.compose)
    alias(libs.plugins.weatherforecast.android.library.jacoco)
}

android {
    namespace = "com.ogl4jo3.weatherforecast.core.designsystem"
    testOptions.unitTests.isIncludeAndroidResources = true
}

dependencies {
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.foundation.layout)
    api(libs.androidx.compose.material.iconsExtended)
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.runtime)
    api(libs.androidx.compose.ui.util)

    implementation(libs.coil.kt.compose)
}
