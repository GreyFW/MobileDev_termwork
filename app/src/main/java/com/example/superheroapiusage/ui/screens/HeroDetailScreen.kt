package com.example.superheroapiusage.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.superheroapiusage.ui.viewmodel.HeroDetailViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroDetailScreen(
    viewModel: HeroDetailViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.hero?.name ?: "О герое") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Error: ${state.error}",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            state.hero != null -> {
                val hero = state.hero!!
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = hero.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(12.dp))
                    Column (
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text("Full name: ${hero.biography.fullName}")
                        Text("Publisher: ${hero.biography.publisher}")
                        Text("Alignment: ${hero.biography.alignment}")

                        Spacer(Modifier.height(16.dp))
                        Divider()
                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Powerstats",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text("Intelligence: ${hero.powerstats.intelligence}")
                        Text("Strength: ${hero.powerstats.strength}")
                        Text("Speed: ${hero.powerstats.speed}")
                        Text("Durability: ${hero.powerstats.durability}")
                        Text("Power: ${hero.powerstats.power}")
                        Text("Combat: ${hero.powerstats.combat}")

                        Spacer(Modifier.height(16.dp))
                        Divider()
                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Work",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text("Occupation: ${hero.work.occupation}")
                        Text("Base: ${hero.work.base}")

                        Spacer(Modifier.height(16.dp))
                        Divider()
                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Connections",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text("Group affiliation: ${hero.connections.groupAffiliation}")
                        Text("Relatives: ${hero.connections.relatives}")
                    }
                }
            }
        }
    }
}
