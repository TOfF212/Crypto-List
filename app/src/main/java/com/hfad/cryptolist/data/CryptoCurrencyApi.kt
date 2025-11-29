package com.hfad.cryptolist.data

import android.util.Log
import com.hfad.cryptolist.domain.CryptoCurrency
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import retrofit2.http.GET

val API_KEY = ""
interface CryptoCurrencyApi {

    @GET("search/trending?x_cg_demo_api_key=CG-AEdLcSCAHfMni1DJ5jhkYU7f")
    suspend fun getCryptoCurrencies(): CryptoListDto
}