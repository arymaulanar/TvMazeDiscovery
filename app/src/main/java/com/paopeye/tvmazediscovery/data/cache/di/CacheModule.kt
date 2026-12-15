package com.paopeye.tvmazediscovery.data.cache.di

import android.content.Context
import androidx.room.Room
import com.paopeye.tvmazediscovery.data.cache.dao.MovieDao
import com.paopeye.tvmazediscovery.data.cache.database.TvMazeDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CacheModule {

    @Provides
    @Singleton
    fun provideTvMazeDatabase(
        @ApplicationContext context: Context
    ): TvMazeDatabase {
        return Room.databaseBuilder(
            context,
            TvMazeDatabase::class.java,
            "tvmaze_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideShowDao(
        database: TvMazeDatabase
    ): MovieDao {
        return database.movieDao()
    }
}