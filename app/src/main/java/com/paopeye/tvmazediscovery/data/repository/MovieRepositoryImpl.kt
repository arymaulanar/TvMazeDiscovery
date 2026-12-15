package com.paopeye.tvmazediscovery.data.repository

import com.paopeye.tvmazediscovery.data.cache.dao.MovieDao
import com.paopeye.tvmazediscovery.data.cache.mapper.toDomain
import com.paopeye.tvmazediscovery.data.mapper.toEntity
import com.paopeye.tvmazediscovery.data.remote.mapper.toDomain
import com.paopeye.tvmazediscovery.data.remote.service.TvMazeService
import com.paopeye.tvmazediscovery.data.safeApiCall
import com.paopeye.tvmazediscovery.data.safeDbCall
import com.paopeye.tvmazediscovery.data.safeDbFlow
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.LIST_MAX_MOVIE
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val service: TvMazeService,
    private val dao: MovieDao
) : MovieRepository {
    override suspend fun getMovieList(): ResultState<List<Movie>> {
        return safeApiCall {
            service.getMovies().take(LIST_MAX_MOVIE).map { it.toDomain() }
        }
    }

    override suspend fun searchMovie(query: String): ResultState<List<Movie>> {
        return safeApiCall {
            service.searchMovie(query).mapNotNull { it.show }.map { it.toDomain() }
        }
    }

    override suspend fun getMovieDetail(id: String): ResultState<Movie> {
        return safeApiCall {
            service.getMovieDetail(id).toDomain()
        }
    }

    override fun getFavoriteMovies(): Flow<ResultState<List<Movie>>> {
        return safeDbFlow {
            dao.getAllFavoritesMovie().map { entity -> entity.map { it.toDomain() } }
        }
    }

    override suspend fun insertFavoriteMovie(movies: List<Movie>): ResultState<Unit> {
        return safeDbCall {
            dao.insertMovies(
                movies.map { it.toEntity() }
            )
        }
    }

    override fun isMovie(movieId: Int): Flow<ResultState<Boolean>> {
        return safeDbFlow {
            dao.isMovieSavedFlow(movieId)
        }
    }

    override suspend fun deleteFavoriteMovie(movieId: Int): ResultState<Unit> {
        return safeDbCall {
            dao.deleteMovieById(movieId)
        }
    }
}