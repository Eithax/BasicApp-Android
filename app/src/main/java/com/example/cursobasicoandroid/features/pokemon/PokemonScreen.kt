package com.example.cursobasicoandroid.features.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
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
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.cursobasicoandroid.R
import com.example.cursobasicoandroid.ui.theme.BackgroundApp
import com.example.cursobasicoandroid.ui.theme.BackgroundComponent
import com.example.cursobasicoandroid.ui.theme.ControlColor
import com.example.cursobasicoandroid.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonScreen(
    onBackSelected: () -> Unit,
    onDetailSelected: (Int) -> Unit
) {

    val listState = rememberLazyListState()

    var query by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var pokemonResponse by remember { mutableStateOf<PokemonListResponse?>(null) }
    var pokemonList by remember { mutableStateOf<List<PokemonSummary>>(emptyList()) }
    var currentOffset by remember { mutableStateOf(0) }
    var isLoadingMore by remember { mutableStateOf(false) }
    var hasMorePages by remember { mutableStateOf(true) }
    val shouldLoadMore by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val totalItems = layoutInfo.totalItemsCount
            val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

            totalItems > 0 && lastVisibleIndex >= totalItems - 4
        }
    }
    val filteredPokemon = remember(pokemonList, query) {
        pokemonList.filter { pokemon ->
            pokemon.name.contains(query, ignoreCase = true)
        }
    }

    // Al poner Unit en la clave, se ejecutará al crear la vista
    LaunchedEffect(Unit) {
        try {
            pokemonResponse = PokemonApi.services.getPokemonList()
            hasMorePages = pokemonResponse?.next != null
            pokemonList = pokemonResponse?.results ?: emptyList()
            currentOffset += pokemonResponse?.results?.size ?: 0
        } catch (e: Exception) {
            error = e.message ?: "Error sin info en la primera carga"
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore && !isLoading && !isLoadingMore && hasMorePages && query.isBlank()) {
            isLoadingMore = true
            try {
                pokemonResponse = PokemonApi.services.getPokemonList(
                    offset = currentOffset,
                    limit = GET_POKEMON_LIMIT
                )
                pokemonList = pokemonList + (pokemonResponse?.results ?: emptyList())
                currentOffset += pokemonResponse?.results?.size ?: 0
                hasMorePages = pokemonResponse?.next != null
            } catch (e: Exception) {
                error = e.message ?: "Error sin info al cargar más Pokémon"
            } finally {
                isLoadingMore = false
            }
        }
    }

    Scaffold(
        containerColor = BackgroundApp,
        topBar = {
            TopAppBar(
                title = { Text("Pokédex") },
                navigationIcon = {
                    IconButton(onClick = { onBackSelected() }) {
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            PokemonSearchBar(
                query = query,
                onValueChanged = { query = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            when{
                isLoading -> {
                    // La información no se ha recibido todavía, es decir,
                    // la petición a la API aún no ha terminado
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = ControlColor)
                    }
                }

                error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        // Se debe mostrar un mensaje de error descriptivo para que
                        // el usuario sepa qué ocurre.
                        Text(error.orEmpty(), color = SecondaryText)
                    }
                }

                filteredPokemon.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        // Búsqueda sin resultados
                        Text("No hay resultados.", color = SecondaryText)
                    }
                }

                else -> {
                    // Info recuperada y lista para mostrarse
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(bottom = 16.dp),
                        state = listState
                    ) {
                        items(
                            filteredPokemon,
                            key = {
                                pokemon -> pokemon.url
                                .trimEnd('/')
                                .substringAfterLast('/')
                                .toIntOrNull() ?: pokemon.url
                            }
                        ){ pokemon ->
                            PokemonItem(
                                pokemon = pokemon,
                                onDetailSelected = onDetailSelected
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PokemonSearchBar(
    query: String,
    onValueChanged: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onValueChanged,
        placeholder = { Text("Buscar Pokémon...") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = SecondaryText,
            unfocusedTextColor = SecondaryText,
            cursorColor = ControlColor
        )
    )
}

@Composable
fun PokemonItem(
    pokemon: PokemonSummary,
    onDetailSelected: (Int) -> Unit
) {
    val id = pokemon.url
        .trimEnd('/')
        .substringAfterLast('/')

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BackgroundComponent
        ),
        onClick = { onDetailSelected(id.toInt()) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = DEFAULT_SPRITE_BASE_URL + "${id}.png",
                contentDescription = pokemon.name + " default sprite",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    id,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    pokemon.name.replaceFirstChar { it.uppercase() },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}