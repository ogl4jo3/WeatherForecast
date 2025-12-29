package com.ogl4jo3.weatherforecast

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.metrics.performance.JankStats
import com.ogl4jo3.weatherforecast.core.data.util.NetworkMonitor
import com.ogl4jo3.weatherforecast.core.designsystem.theme.WeatherForecastTheme
import com.ogl4jo3.weatherforecast.ui.WfApp
import com.ogl4jo3.weatherforecast.ui.rememberWfAppState
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    /**
     * Lazily inject [JankStats], which is used to track jank throughout the app.
     */
    @Inject
    lateinit var lazyStats: dagger.Lazy<JankStats>

    @Inject
    lateinit var networkMonitor: NetworkMonitor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appState = rememberWfAppState(
                networkMonitor = networkMonitor,
            )
            WeatherForecastTheme {
                WfApp(appState)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        lazyStats.get().isTrackingEnabled = true
    }

    override fun onPause() {
        super.onPause()
        lazyStats.get().isTrackingEnabled = false
    }
}
