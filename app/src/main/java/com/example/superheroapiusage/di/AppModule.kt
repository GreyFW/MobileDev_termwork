package com.example.superheroapiusage.di

import android.app.Application
import androidx.room.Room
import com.example.superheroapiusage.data.local.HeroDatabase
import com.example.superheroapiusage.data.remote.HeroApi
import com.example.superheroapiusage.data.remote.HeroApi.Companion.BASE_URL
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

    @Provides
    @Singleton
    fun provideHeroApi(
        client: OkHttpClient,
        gson: Gson
    ): HeroApi =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(HeroApi::class.java)

    @Provides
    @Singleton
    fun provideHeroDatabase(app: Application): HeroDatabase =
        Room.databaseBuilder(
            app,
            HeroDatabase::class.java,
            "heroes.db"
        ).build()

    @Provides
    @Singleton
    fun provideHeroDao(db: HeroDatabase) = db.heroDao()
}
