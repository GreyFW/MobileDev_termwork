package com.example.superheroapiusage.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.superheroapiusage.ui.viewmodel.HeroListItem
import com.example.superheroapiusage.ui.viewmodel.HeroesEvent
import com.example.superheroapiusage.ui.viewmodel.HeroesViewModel
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.asPaddingValues

@Composable
fun HeroesScreen(
    viewModel: HeroesViewModel = hiltViewModel(),
    onHeroClick: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier
                        .fillMaxSize()
                        .padding(WindowInsets.statusBars.asPaddingValues())) {
        SearchBar(
            query = state.query,
            onQueryChange = { viewModel.onEvent(HeroesEvent.OnQueryChange(it)) },
            onSearch = { viewModel.onEvent(HeroesEvent.OnSearchClick) }
        )

        // Состояния UI
        when {
            state.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            state.error != null -> {
                ErrorMessage(error = state.error!!)
            }
            state.heroes.isEmpty() -> {
                EmptyState()
            }
            else -> {
                HeroList(heroes = state.heroes, onHeroClick = onHeroClick)
            }
        }
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("Поиск героев...") },
            singleLine = true
        )
        Spacer(Modifier.width(8.dp))
        Button(onClick = onSearch) {
            Text("Найти")
        }
    }
}

@Composable
private fun HeroList(
    heroes: List<HeroListItem>,
    onHeroClick: (String) -> Unit
) {
    LazyColumn {
        items(heroes) { hero ->
            HeroListItem(hero = hero, onClick = { onHeroClick(hero.id) })
        }
    }
}

@Composable
private fun HeroListItem(
    hero: HeroListItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(16.dp))
            Text(hero.name, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun ErrorMessage(error: String) {
    val userMessage = if (error.contains("non-null is null")) {
        "Что-то не так с данными. Попробуйте другой запрос."
    } else {
        error
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ошибка: $error",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
private fun EmptyState() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Не найдено героев",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "Попробуйте изменить запрос",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

