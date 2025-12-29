import com.ogl4jo3.weatherforecast.WfBuildType
import java.util.Properties

plugins {
    alias(libs.plugins.weatherforecast.android.application)
    alias(libs.plugins.weatherforecast.android.application.compose)
    alias(libs.plugins.weatherforecast.android.application.flavors)
    alias(libs.plugins.weatherforecast.android.application.jacoco)
    alias(libs.plugins.weatherforecast.hilt)
    alias(libs.plugins.kotlin.serialization)
}


android {
    namespace = "com.ogl4jo3.weatherforecast"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "com.ogl4jo3.weatherforecast"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        val localProperties = Properties()
        val localPropertiesFile = rootProject.file("local.properties")

        if (localPropertiesFile.exists()) {
            localProperties.load(localPropertiesFile.inputStream())
        }
        val openWeatherApiKey: String = localProperties.getProperty("OPEN_WEATHER_API_KEY") ?: ""
        buildConfigField(
            "String",
            "OPEN_WEATHER_API_KEY",
            "\"$openWeatherApiKey\""
        )
    }

    buildTypes {
        debug {
            applicationIdSuffix = WfBuildType.DEBUG.applicationIdSuffix
        }
        release {
            isMinifyEnabled = true
            applicationIdSuffix = WfBuildType.RELEASE.applicationIdSuffix
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {

    implementation(projects.feature.weather)

    implementation(projects.core.common)
    implementation(projects.core.data)
    implementation(projects.core.designsystem)
    implementation(projects.core.model)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.profileinstaller)
    implementation(libs.kotlinx.coroutines.guava)
    implementation(libs.androidx.metrics)


    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
