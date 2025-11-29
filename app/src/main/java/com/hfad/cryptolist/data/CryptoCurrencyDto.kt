package com.hfad.cryptolist.data


data class CryptoListDto(
    val coins: List<CoinWrapperDto>
)

data class CoinWrapperDto(
    val item: CryptoDto
)

data class CryptoDto (
    val name: String,
    val small: String,
    val data: CryptoInfoDto
)

data class CryptoInfoDto(
    val price: Double
)