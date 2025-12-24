package com.example.superheroapiusage.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.superheroapiusage.data.local.HeroEntity
import com.example.superheroapiusage.data.repository.HeroRepository
import com.example.superheroapiusage.data.repository.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.map
import javax.inject.Inject

data class HeroesUiState(
    val isLoading: Boolean = false,
    val heroes: List<HeroListItem> = emptyList(),
    val error: String? = null,
    val query: String = ""
)

data class HeroListItem(
    val id: String,
    val name: String,
    val imageUrl: String
)

sealed class HeroesEvent {
    data class OnQueryChange(val value: String) : HeroesEvent()
    object OnSearchClick : HeroesEvent()
}

@HiltViewModel
class HeroesViewModel @Inject constructor(
    private val repository: HeroRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HeroesUiState())
    val state: StateFlow<HeroesUiState> = _state

    fun onEvent(event: HeroesEvent) {
        when (event) {
            is HeroesEvent.OnQueryChange -> {
                _state.value = _state.value.copy(query = event.value)
            }
            HeroesEvent.OnSearchClick -> {
                search()
            }
        }
    }

    private fun HeroEntity.toListItem() = HeroListItem(
        id = id,
        name = name,
        imageUrl = imageUrl
    )

    private fun search() {
        val q = _state.value.query.trim()

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            // Сначала загружаем из сети
            when (val result = repository.refreshHeroes(q)) {
                is Resource.Error -> {
                    _state.value = _state.value.copy(isLoading = false, error = result.message)
                }
                is Resource.Success -> {
                    _state.value = _state.value.copy(isLoading = false)
                }
                is Resource.Loading -> Unit
            }
        }

        // Берём изменения из БД
        viewModelScope.launch {
            repository.observeHeroes(q)
                .map { entities -> entities.map { it.toListItem() } }
                .collect { heroes ->
                    _state.value = _state.value.copy(heroes = heroes)
                }
        }
    }
}
