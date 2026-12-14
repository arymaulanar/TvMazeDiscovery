package com.paopeye.tvmazediscovery.data.remote.service

import retrofit2.http.GET

interface TvMazeService {
    @GET("shows")
    suspend fun getMovies()
}