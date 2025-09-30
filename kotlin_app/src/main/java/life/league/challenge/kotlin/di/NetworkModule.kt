package life.league.challenge.kotlin.di

import HomeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import life.league.challenge.kotlin.data.api.Api
import life.league.challenge.kotlin.data.local.AppDatabase
import life.league.challenge.kotlin.data.repository.IHomeRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/**
 * Hilt module to provide network-related dependencies:
 * - Retrofit instance
 * - Api service
 * - Repository
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://northamerica-northeast1-league-engineering-hiring.cloudfunctions.net/mobile-challenge-api/"

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit): Api = retrofit.create(Api::class.java)

    @Provides
    @Singleton
    fun provideRepository(api: Api, db: AppDatabase): IHomeRepository = HomeRepository(api,db)
}
