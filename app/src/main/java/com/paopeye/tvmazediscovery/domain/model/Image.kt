package com.paopeye.tvmazediscovery.domain.model

import com.paopeye.tvmazediscovery.kit.extension.emptyString

data class Image(
    var medium: String = emptyString(),
    var original: String = emptyString()
)
