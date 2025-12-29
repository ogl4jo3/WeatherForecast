package com.ogl4jo3.weatherforecast.core.network.di

import androidx.tracing.trace
import com.ogl4jo3.weatherforecast.core.network.BuildConfig
import com.ogl4jo3.weatherforecast.core.network.NetworkConfig
import com.ogl4jo3.weatherforecast.core.network.WfNetworkDataSource
import com.ogl4jo3.weatherforecast.core.network.retrofit.RetrofitWfNetworkApi
import com.ogl4jo3.weatherforecast.core.network.retrofit.RetrofitWfNetworkDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {

    @Provides
    @Singleton
    fun providesNetworkJson(): Json = Json {
        ignoreUnknownKeys = true
    }

    @Provides
    @Singleton
    fun okHttpCallFactory(): Call.Factory = trace("WfOkHttpClient") {
        OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor()
                    .apply {
                        if (BuildConfig.DEBUG) {
                            setLevel(HttpLoggingInterceptor.Level.BODY)
                        }
                    },
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofitWfNetworkApi(
        networkJson: Json,
        okhttpCallFactory: dagger.Lazy<Call.Factory>,
        networkConfig: NetworkConfig,
    ): RetrofitWfNetworkApi {
        val networkApi = trace("RetrofitWfNetwork") {
            Retrofit.Builder()
                .baseUrl(networkConfig.weatherApiBaseUrl)
                // We use callFactory lambda here with dagger.Lazy<Call.Factory>
                // to prevent initializing OkHttp on the main thread.
                .callFactory { okhttpCallFactory.get().newCall(it) }
                .addConverterFactory(
                    networkJson.asConverterFactory("application/json".toMediaType()),
                )
                .build()
                .create(RetrofitWfNetworkApi::class.java)
        }
        return networkApi
    }

    @Provides
    @Singleton
    fun provideWfNetworkDataSource(
        networkConfig: NetworkConfig,
        networkApi: RetrofitWfNetworkApi,
    ): WfNetworkDataSource {
        return RetrofitWfNetworkDataSource(networkConfig, networkApi)
    }
}
