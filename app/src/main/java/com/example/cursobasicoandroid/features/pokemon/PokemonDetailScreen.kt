package com.example.cursobasicoandroid.features.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.cursobasicoandroid.R
import com.example.cursobasicoandroid.features.pokemon.composables.PokemonInfoListCard
import com.example.cursobasicoandroid.features.pokemon.composables.PokemonSpriteCard
import com.example.cursobasicoandroid.ui.theme.BackgroundApp
import com.example.cursobasicoandroid.ui.theme.BackgroundComponent
import com.example.cursobasicoandroid.ui.theme.ControlColor
import com.example.cursobasicoandroid.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailScreen(
    onBackSelected: () -> Unit,
    id: Int
) {

    var isLoading by remember { mutableStateOf(true) }
    var pokemon by remember { mutableStateOf<Pokemon?>(null) }
    var species by remember { mutableStateOf<PokemonSpeciesResponse?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var pokedexData by remember { mutableStateOf<PokemonDetailSectionUI?>(null) }
    var trainingData by remember { mutableStateOf<PokemonDetailSectionUI?>(null) }
    var breedingData by remember { mutableStateOf<PokemonDetailSectionUI?>(null) }

    LaunchedEffect(Unit) {
        try {
            pokemon = PokemonApi.services.getPokemonById(id.toString())
            species = PokemonApi.services.getPokemonSpeciesById(id.toString())
            val speciesGenus = species?.genera?.firstOrNull { it.language.name == "en"}?.genus ?: "-"

            pokedexData = PokemonDetailSectionUI(
                title = "Pokédex data",
                rows = listOf(
                    InfoRowUI(label = "National N°", content = RowContentUI.Text(pokemon?.id.toString().padStart(4, '0'))),
                    InfoRowUI(label = "Type", content = RowContentUI.TypeBadges(pokemon?.types!!.map {it.type.name })),
                    InfoRowUI(label = "Species", content = RowContentUI.Text(speciesGenus)),
                    InfoRowUI(
                        label = "Height",
                        content = RowContentUI.Text(
                            value = if(pokemon?.height != null) {
                                "${pokemon?.height!! / 10.0} m"
                            } else {
                                "-"
                            }
                        )
                    ),
                    InfoRowUI(
                        label = "Weight",
                        content = RowContentUI.Text(
                            value = if (pokemon?.weight != null) {
                                "${pokemon?.weight!! / 10.0} kg"
                            } else {
                                "-"
                            }
                        )
                    ),
                    InfoRowUI(
                        label = "Abilities",
                        content = RowContentUI.Lines(
                            items = pokemon?.abilities!!.map {
                                if (it.isHidden) {
                                    "${it.ability.name.replaceFirstChar { it.uppercase() }} (hidden)"
                                } else {
                                    "${it.slot}. ${it.ability.name.replaceFirstChar { it.uppercase() }}"
                                }
                            }
                        )
                    )
                )
            )

            trainingData = PokemonDetailSectionUI(
                title = "Training",
                rows = listOf(
                    InfoRowUI(label = "Catch Rate", content = RowContentUI.Text(value = species?.captureRate?.toString() ?: "-")),
                    InfoRowUI(label = "Base Friendship", content = RowContentUI.Text(value = species?.baseFriendship?.toString() ?: "-")),
                    InfoRowUI(label = "Base Exp.", content = RowContentUI.Text(value = pokemon?.baseExperience?.toString() ?: "-")),
                    InfoRowUI(label = "Growth Rate", content = RowContentUI.Text(
                        value = species
                            ?.growthRate
                            ?.name
                            ?.replaceFirstChar { it.uppercase() }
                            ?.replaceAfter("-", species?.growthRate?.name?.substringAfter("-")?.replaceFirstChar { it.uppercase() } ?: "")
                            ?.replace("-", " ") ?: "-"
                    ))
                )
            )

            breedingData = PokemonDetailSectionUI(
                title = "Breeding",
                rows = listOf(
                    InfoRowUI(label = "Egg Groups", content = RowContentUI.Text(
                        value = if ((species?.eggsGroups ?: emptyList()).size == 1) {
                            species?.eggsGroups?.firstOrNull()?.name?.replaceFirstChar { it.uppercase() } ?: "-"
                        } else {
                            species?.eggsGroups?.joinToString(", ") { it.name.replaceFirstChar { c -> c.uppercase() } }?.ifEmpty { "-" } ?: "-"
                        }
                    )),
                    InfoRowUI(label = "Gender", content = RowContentUI.Text(value = genderToString(species?.genderRate))),
                    InfoRowUI(label = "Egg Cycles", content = RowContentUI.Text(value = species?.eggCycles?.toString() ?: "-"))
                )
            )
        } catch (e: Exception) {
            error = e.message ?: "Error sin info al recuperar la información del Pokémon con id $id"
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        containerColor = BackgroundApp,
        topBar = {
            TopAppBar(
                title = { Text(pokemon?.name?.replaceFirstChar { it.uppercase() } ?: "Detalle de Pokémon") },
                navigationIcon = {
                    IconButton(onClick = onBackSelected) {
                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            contentDescription = "Back arrow"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = ControlColor)
                }
            }

            error != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(error.orEmpty(), color = SecondaryText)
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        PokemonInfoListCard(
                            modifier = Modifier
                                .weight(1f),
                            pokemon = pokedexData!!
                        )

                        PokemonSpriteCard(
                            pokemon = pokemon,
                            modifier = Modifier
                                .weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        PokemonInfoListCard(
                            modifier = Modifier
                                .weight(1f),
                            pokemon = trainingData!!
                        )

                        PokemonInfoListCard(
                            modifier = Modifier
                                .weight(1f),
                            pokemon = breedingData!!
                        )
                    }


                }
            }
        }


    }
}

fun genderToString(
    genderRate: Int?
): String {
    if (genderRate == null || genderRate == -1) {
        return "-"
    } else {
        val female = genderRate * 100 / 8.0
        val male = 100.0 - female
        return "$male% male, $female% female"
    }
}