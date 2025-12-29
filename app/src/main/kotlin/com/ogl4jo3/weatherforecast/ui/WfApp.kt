package com.ogl4jo3.weatherforecast.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ogl4jo3.weatherforecast.feature.weather.WeatherScreen

@Composable
fun WfApp(
    appState: WfAppState,
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        WeatherScreen(
            modifier = Modifier.padding(innerPadding),
        )
    }
}
