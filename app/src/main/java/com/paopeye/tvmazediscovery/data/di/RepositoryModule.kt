package com.paopeye.tvmazediscovery.data.di

import com.paopeye.tvmazediscovery.data.repository.MovieRepositoryImpl
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMovieRepository(
        implementation: MovieRepositoryImpl
    ): MovieRepository
}