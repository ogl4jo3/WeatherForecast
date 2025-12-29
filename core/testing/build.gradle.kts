plugins {
    alias(libs.plugins.weatherforecast.android.library)
    alias(libs.plugins.weatherforecast.hilt)
}

android {
    namespace = "com.ogl4jo3.weatherforecast.core.testing"
}

dependencies {
    api(libs.kotlinx.coroutines.test)
    api(projects.core.common)
    api(projects.core.data)
    api(projects.core.model)


    implementation(libs.androidx.test.rules)
    implementation(libs.hilt.android.testing)
    implementation(libs.kotlinx.datetime)
}
