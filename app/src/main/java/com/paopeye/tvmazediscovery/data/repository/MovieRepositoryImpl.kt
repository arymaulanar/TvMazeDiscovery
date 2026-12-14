package com.paopeye.tvmazediscovery.data.repository

import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository

class MovieRepositoryImpl(): MovieRepository {
    override suspend fun getMovieList(): List<Movie> {
        TODO("Not yet implemented")
    }
}