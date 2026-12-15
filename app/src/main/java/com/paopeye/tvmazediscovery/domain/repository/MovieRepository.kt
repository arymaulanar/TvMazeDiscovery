package com.paopeye.tvmazediscovery.domain.repository

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState

interface MovieRepository {
    suspend fun getMovieList(): ResultState<List<Movie>>
    suspend fun searchMovie(query: String): ResultState<List<Movie>>
    suspend fun getMovieDetail(id: String): ResultState<Movie>
}
