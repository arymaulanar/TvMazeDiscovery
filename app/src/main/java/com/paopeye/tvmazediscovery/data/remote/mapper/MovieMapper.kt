package com.paopeye.tvmazediscovery.data.remote.mapper

import com.paopeye.tvmazediscovery.data.remote.dto.MovieDto
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.kit.extension.orEmpty


fun MovieDto.toDomain() = Movie(
    identifier = identifier.orEmpty(),
    name = name.orEmpty(),
    genres = genres.orEmpty(),
    status = status.orEmpty(),
    runtimeInMinutes = runtime.orEmpty().toString(),
    summary = summary.orEmpty(),
    imageUrl = image?.original ?: image?.medium.orEmpty(),
    detailUrl = detailUrl?.self?.href.orEmpty(),
    rating = rating?.average.orEmpty().toString()
)
