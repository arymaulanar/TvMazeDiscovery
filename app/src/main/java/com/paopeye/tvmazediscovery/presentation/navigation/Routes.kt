package com.paopeye.tvmazediscovery.presentation.navigation

import kotlinx.serialization.Serializable


@Serializable
object Dashboard

@Serializable
data class Detail(
    val movieId: String
)
