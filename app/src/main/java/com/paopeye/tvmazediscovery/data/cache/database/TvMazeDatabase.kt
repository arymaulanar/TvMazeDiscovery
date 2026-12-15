package com.paopeye.tvmazediscovery.data.cache.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.paopeye.tvmazediscovery.data.cache.dao.MovieDao
import com.paopeye.tvmazediscovery.data.cache.entity.MovieEntity
import com.paopeye.tvmazediscovery.data.cache.typeconverter.MovieTypeConverter

@Database(
    entities = [MovieEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(MovieTypeConverter::class)
abstract class TvMazeDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao
}