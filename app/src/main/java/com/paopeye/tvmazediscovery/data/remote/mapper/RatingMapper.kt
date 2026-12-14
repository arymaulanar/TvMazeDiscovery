package com.paopeye.tvmazediscovery.data.remote.mapper

import com.paopeye.tvmazediscovery.data.remote.dto.RatingDto
import com.paopeye.tvmazediscovery.domain.model.Rating
import com.paopeye.tvmazediscovery.kit.extension.orEmpty

fun RatingDto.toDomain() = Rating(
    average = average.orEmpty()
)
