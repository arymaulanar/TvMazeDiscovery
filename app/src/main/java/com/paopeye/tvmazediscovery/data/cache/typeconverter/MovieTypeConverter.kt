package com.paopeye.tvmazediscovery.data.cache.typeconverter

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MovieTypeConverter {
    private val gson = Gson()

    @TypeConverter
    fun fromGenres(value: List<String>): String =
        gson.toJson(value)

    @TypeConverter
    fun toGenres(value: String): List<String> =
        gson.fromJson(
            value,
            object : TypeToken<List<String>>() {}.type
        )
}