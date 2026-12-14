package com.paopeye.tvmazediscovery.data.remote.interceptor

import com.paopeye.tvmazediscovery.BuildConfig
import okhttp3.logging.HttpLoggingInterceptor

fun getHttpLoggingInterceptor(): HttpLoggingInterceptor {
    val httpLogInterceptor = HttpLoggingInterceptor()
    var level = HttpLoggingInterceptor.Level.NONE
    if (BuildConfig.DEBUG) {
        level = HttpLoggingInterceptor.Level.BODY
    }
    httpLogInterceptor.level = level
    return httpLogInterceptor
}
