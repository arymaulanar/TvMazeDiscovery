package com.paopeye.tvmazediscovery.data.remote.mapper

import com.paopeye.tvmazediscovery.data.remote.dto.ImageDto
import com.paopeye.tvmazediscovery.domain.model.Image


fun ImageDto.toDomain() = Image(
    original = original.orEmpty(),
    medium = medium.orEmpty()
)
