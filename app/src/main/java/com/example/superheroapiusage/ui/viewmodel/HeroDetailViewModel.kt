package com.example.superheroapiusage.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.superheroapiusage.data.model.Hero
import com.example.superheroapiusage.data.repository.HeroRepository
import com.example.superheroapiusage.data.repository.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HeroDetailUiState(
    val isLoading: Boolean = false,
    val hero: Hero? = null,
    val error: String? = null
)

@HiltViewModel
class HeroDetailViewModel @Inject constructor(
    private val repository: HeroRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(HeroDetailUiState())
    val state: StateFlow<HeroDetailUiState> = _state

    private val heroId: String = checkNotNull(savedStateHandle["heroId"])

    init {
        loadHero()
    }

    private fun loadHero() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            when (val result = repository.getHeroById(heroId)) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        hero = result.data
                    )
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    // можно игнорировать, мы уже выставили isLoading = true
                }
            }
        }
    }
}
