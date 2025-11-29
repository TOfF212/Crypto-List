package com.hfad.cryptolist

import com.hfad.cryptolist.data.CryptoCurrencyApi
import com.hfad.cryptolist.data.CryptoCurrencyRepositoryImpl
import com.hfad.cryptolist.domain.CryptoCurrency
import com.hfad.cryptolist.domain.CryptoCurrencyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    @Singleton
    fun provideCryptoCurrencyRepository(api: CryptoCurrencyApi): CryptoCurrencyRepository = CryptoCurrencyRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit=
        Retrofit.Builder()
            .baseUrl("https://api.coingecko.com/api/v3/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideCryptoCurrencyApi(retrofit: Retrofit): CryptoCurrencyApi =
        retrofit.create(CryptoCurrencyApi::class.java)
}