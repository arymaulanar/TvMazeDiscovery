package com.paopeye.tvmazediscovery.data.repository

import com.paopeye.tvmazediscovery.data.remote.mapper.toDomain
import com.paopeye.tvmazediscovery.data.remote.service.TvMazeService
import com.paopeye.tvmazediscovery.data.safeApiCall
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.LIST_MAX_MOVIE
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(private val service: TvMazeService) :
    MovieRepository {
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
}