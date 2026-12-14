package com.paopeye.tvmazediscovery.data.repository

import com.paopeye.tvmazediscovery.data.remote.mapper.toDomain
import com.paopeye.tvmazediscovery.data.remote.service.TvMazeService
import com.paopeye.tvmazediscovery.data.safeApiCall
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(private val service: TvMazeService) :
    MovieRepository {
    override suspend fun getMovieList(): ResultState<List<Movie>> {
        return safeApiCall {
            service.getMovies().map { it.toDomain() }
        }
    }
}