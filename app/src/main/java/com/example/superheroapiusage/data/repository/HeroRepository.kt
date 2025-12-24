package com.example.superheroapiusage.data.repository

import com.example.superheroapiusage.data.local.HeroDao
import com.example.superheroapiusage.data.local.HeroEntity
import com.example.superheroapiusage.data.mapper.toEntity
import com.example.superheroapiusage.data.model.Hero
import com.example.superheroapiusage.data.remote.HeroApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

// Обёртка для результата
sealed class Resource<T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error<T>(val message: String) : Resource<T>()
    class Loading<T> : Resource<T>()
}

@Singleton
class HeroRepository @Inject constructor(
    private val api: HeroApi,
    private val dao: HeroDao
) {
    // Сеть -> кэш (Room)
    suspend fun refreshHeroes(query: String): Resource<Unit> =
        withContext(Dispatchers.IO) {
            try {
                val response = api.searchHeroes(query)
                if (response.response != "success" || response.results.isNullOrEmpty()) {
                    // очищаем список или просто возвращаем ошибку
                    dao.clearHeroes()
                    return@withContext Resource.Error("Не нашлось героев")
                }
                val entities = response.results.map { it.toEntity() }
                dao.insertHeroes(entities)
                Resource.Success(Unit)
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Неизвестная ошибка")
            }
    }

    fun observeHeroes(query: String): Flow<List<HeroEntity>> {
        return if (query.isBlank()) {
            dao.getAllHeroes()
        } else {
            dao.searchHeroes(query)
        }
    }

    suspend fun getHeroById(id: String): Resource<Hero> =
        withContext(Dispatchers.IO) {
            try {
                Resource.Success(api.getHeroById(id))
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Неизвестная ошибка")
            }
        }
}
