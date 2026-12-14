package com.paopeye.tvmazediscovery.data.remote.service

import com.paopeye.tvmazediscovery.data.remote.dto.MovieDto
import retrofit2.http.GET

interface TvMazeService {
    @GET("shows")
    suspend fun getMovies(): List<MovieDto>
}