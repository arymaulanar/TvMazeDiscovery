package com.paopeye.tvmazediscovery.data.remote.service

import com.paopeye.tvmazediscovery.data.remote.dto.MovieDto
import com.paopeye.tvmazediscovery.data.remote.dto.MovieSearchDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TvMazeService {
    @GET("shows")
    suspend fun getMovies(): List<MovieDto>

    @GET("search/shows")
    suspend fun searchMovie(
        @Query("q") query: String
    ): List<MovieSearchDto>

    @GET("shows/{id}")
    suspend fun getMovieDetail(
        @Path("id") movieId: String,
    ): MovieDto
}