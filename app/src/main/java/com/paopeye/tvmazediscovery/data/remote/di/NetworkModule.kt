package com.paopeye.tvmazediscovery.data.remote.di

import com.paopeye.tvmazediscovery.BuildConfig
import com.paopeye.tvmazediscovery.data.remote.base.Network
import com.paopeye.tvmazediscovery.data.remote.service.TvMazeService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = Network.getOkHttpClient()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
    ): Retrofit = Network.getRetrofit(BuildConfig.BASE_URL, okHttpClient)

    @Provides
    @Singleton
    fun provideTvMazeService(
        retrofit: Retrofit
    ): TvMazeService = retrofit.create(TvMazeService::class.java)
}