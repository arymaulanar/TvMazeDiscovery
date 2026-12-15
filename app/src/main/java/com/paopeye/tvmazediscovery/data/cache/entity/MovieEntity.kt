package com.paopeye.tvmazediscovery.data.cache.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class MovieEntity(
    @PrimaryKey
    val identifier: Int? = null,
    val detailUrl: String? = null,
    val name: String? = null,
    val genres: List<String>? = null,
    val status: String? = null,
    val runtimeInMinutes: String? = null,
    val summary: String? = null,
    val imageUrl: String? = null,
    val rating: String? = null,
)
