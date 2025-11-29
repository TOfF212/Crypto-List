package com.hfad.cryptolist.domain

import com.hfad.cryptolist.data.CryptoCurrencyApi
import kotlinx.coroutines.flow.Flow

interface CryptoCurrencyRepository {
    fun getCryptoCurrency(): Flow<List<CryptoCurrency>>
}