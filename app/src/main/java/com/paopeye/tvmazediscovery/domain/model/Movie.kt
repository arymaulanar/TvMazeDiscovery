package com.paopeye.tvmazediscovery.domain.model

import com.paopeye.tvmazediscovery.kit.extension.emptyString

data class Movie(
    val identifier: String = emptyString(),
    val name: String = emptyString(),
    val genres: List<String> = emptyList(),
    val status: String = emptyString(),
    val runtimeInMinutes: String = emptyString(),
    val summary: String = emptyString(),
    val imageUrl: String = emptyString(),
    val detailUrl: String = emptyString()
)
