package com.paopeye.tvmazediscovery.data.cache.mapper

import com.paopeye.tvmazediscovery.data.cache.entity.MovieEntity
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.kit.extension.orEmpty

fun MovieEntity.toDomain() = Movie(
    identifier = identifier.orEmpty(),
    name = name.orEmpty(),
    genres = genres.orEmpty(),
    status = status.orEmpty(),
    runtimeInMinutes = runtimeInMinutes.orEmpty(),
    summary = summary.orEmpty(),
    imageUrl = imageUrl.orEmpty(),
    detailUrl = detailUrl.orEmpty(),
    rating = rating.orEmpty()
)