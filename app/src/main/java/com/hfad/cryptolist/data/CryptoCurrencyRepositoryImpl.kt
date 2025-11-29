package com.hfad.cryptolist.data
import com.hfad.cryptolist.domain.CryptoCurrency
import  com.hfad.cryptolist.domain.CryptoCurrencyRepository
import dagger.Provides
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map


class CryptoCurrencyRepositoryImpl (private val api: CryptoCurrencyApi): CryptoCurrencyRepository {


    override fun getCryptoCurrency(): Flow<List<CryptoCurrency>> = flow{
        val response = api.getCryptoCurrencies()
        val domainList = response.coins
            .map{wrapper ->
                CryptoCurrency(
                    image = wrapper.item.small,
                    name = wrapper.item.name,
                    price = "%.3f".format(wrapper.item.data.price)
                )
            }
        emit(domainList)
    }.catch { e->
        emit(emptyList())
    }
}