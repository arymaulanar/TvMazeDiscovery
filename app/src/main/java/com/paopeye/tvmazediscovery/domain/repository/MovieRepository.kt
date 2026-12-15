package com.paopeye.tvmazediscovery.domain.repository

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getMovieList(): ResultState<List<Movie>>
    suspend fun searchMovie(query: String): ResultState<List<Movie>>
    suspend fun getMovieDetail(id: String): ResultState<Movie>
    fun getFavoriteMovies(): Flow<ResultState<List<Movie>>>
    suspend fun insertFavoriteMovie(movies: List<Movie>): ResultState<Unit>
    fun isMovie(movieId: Int): Flow<ResultState<Boolean>>
    suspend fun deleteFavoriteMovie(movieId: Int): ResultState<Unit>
}
