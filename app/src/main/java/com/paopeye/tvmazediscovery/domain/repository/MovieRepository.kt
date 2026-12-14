package com.paopeye.tvmazediscovery.domain.repository

import com.paopeye.tvmazediscovery.domain.model.Movie

interface MovieRepository {
    suspend fun getMovieList(): List<Movie>
}
