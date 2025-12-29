package com.ogl4jo3.weatherforecast.core.network

import javax.inject.Qualifier
import kotlin.annotation.AnnotationRetention.RUNTIME

@Qualifier
@Retention(RUNTIME)
annotation class Dispatcher(val wfDispatcher: WfDispatchers)

enum class WfDispatchers {
    Default,
    IO,
}
