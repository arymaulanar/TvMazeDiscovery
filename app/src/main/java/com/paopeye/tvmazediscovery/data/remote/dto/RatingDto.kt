package com.paopeye.tvmazediscovery.data.remote.dto

import com.paopeye.tvmazediscovery.kit.extension.emptyBigDecimal
import java.math.BigDecimal

data class RatingDto(
    val average: BigDecimal? = emptyBigDecimal()
)
