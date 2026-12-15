package com.paopeye.tvmazediscovery.data.mapper

import com.paopeye.tvmazediscovery.data.cache.entity.MovieEntity
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.kit.extension.orEmpty

fun Movie.toEntity() = MovieEntity(
    identifier = identifier.orEmpty(),
    name = name,
    genres = genres.orEmpty(),
    status = status,
    runtimeInMinutes = runtimeInMinutes,
    summary = summary,
    imageUrl = imageUrl,
    detailUrl = detailUrl,
    rating = rating
)