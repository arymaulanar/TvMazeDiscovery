package com.paopeye.tvmazediscovery.data.cache.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.paopeye.tvmazediscovery.data.cache.entity.MovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {
    @Query("SELECT * FROM favorites")
    fun getAllFavoritesMovie(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM favorites WHERE identifier = :movieId")
    suspend fun getMovieById(movieId: Int): MovieEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(shows: List<MovieEntity>)

    @Query("DELETE FROM favorites WHERE identifier = :movieId")
    suspend fun deleteMovieById(movieId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE identifier = :movieId)")
    fun isMovieSavedFlow(movieId: Int): Flow<Boolean>
}
