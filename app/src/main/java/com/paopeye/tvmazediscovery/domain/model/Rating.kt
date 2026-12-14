package com.paopeye.tvmazediscovery.domain.model

import com.paopeye.tvmazediscovery.kit.extension.emptyBigDecimal
import java.math.BigDecimal

data class Rating(
    val average: BigDecimal = emptyBigDecimal()
)
