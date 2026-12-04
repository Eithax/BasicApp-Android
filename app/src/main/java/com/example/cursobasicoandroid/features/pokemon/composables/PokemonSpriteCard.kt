package com.example.cursobasicoandroid.features.pokemon.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.cursobasicoandroid.features.pokemon.Pokemon
import com.example.cursobasicoandroid.ui.theme.BackgroundApp
import com.example.cursobasicoandroid.ui.theme.BackgroundComponent
import com.example.cursobasicoandroid.ui.theme.SecondaryText

@Composable
fun PokemonSpriteCard(
    modifier: Modifier = Modifier,
    pokemon: Pokemon?
) {

    val spriteOptions = remember(pokemon?.sprites) {
        listOfNotNull(
            pokemon?.sprites?.frontDefault?.let { "Default" to it },
            pokemon?.sprites?.backDefault?.let { "Back" to it },
            pokemon?.sprites?.frontShiny?.let { "Shiny" to it },
            pokemon?.sprites?.backShiny?.let { "Back Shiny" to it }
        )
    }

    var selectedSprite by remember(pokemon?.sprites) { mutableStateOf(pokemon?.sprites?.frontDefault) }

    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BackgroundApp
        ),
        border = BorderStroke(
            width = 2.dp,
            color = SecondaryText
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = selectedSprite,
                contentDescription = "${pokemon?.name} sprite",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    items = spriteOptions,
                    key = { (label, url) -> "$label-$url" }
                ) { (label, url) ->
                    val isSelected = selectedSprite == url

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = BackgroundApp
                        ),
                        onClick = { selectedSprite = url },
                        border = if (isSelected) {
                            BorderStroke(
                                width = 2.dp,
                                color = SecondaryText
                            )
                        } else {
                            null
                        }
                    ) {
                        AsyncImage(
                            model = url,
                            contentDescription = "${pokemon?.name} $label",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .size(72.dp)
                                .padding(3.dp)
                        )
                    }
                }
            }
        }
    }
}