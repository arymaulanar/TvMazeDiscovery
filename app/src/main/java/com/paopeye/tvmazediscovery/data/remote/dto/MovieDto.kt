package com.paopeye.tvmazediscovery.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.paopeye.tvmazediscovery.kit.extension.emptyString

data class MovieDto(
    @SerializedName("id")
    val identifier: Int? = null,

    @SerializedName("_links")
    val detailUrl: LinksDto? = null,

    val name: String? = null,
    val genres: List<String>? = null,
    val status: String? = null,
    val runtime: Int? = null,
    val averageRuntime : Int? = null,
    val summary: String? = null,
    val image: ImageDto? = null,
    val rating: RatingDto? = null,
)
