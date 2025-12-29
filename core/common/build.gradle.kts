plugins {
    alias(libs.plugins.weatherforecast.jvm.library)
    alias(libs.plugins.weatherforecast.hilt)
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.turbine)
}
