package com.example.cursobasicoandroid.features.pokemon.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cursobasicoandroid.features.pokemon.PokemonDetailSectionUI
import com.example.cursobasicoandroid.features.pokemon.RowContentUI
import com.example.cursobasicoandroid.ui.theme.BackgroundComponent
import com.example.cursobasicoandroid.ui.theme.SecondaryText

@Composable
fun PokemonInfoListCard(
    modifier: Modifier = Modifier,
    pokemon: PokemonDetailSectionUI
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BackgroundComponent
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(
                pokemon.title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.White
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            pokemon.rows.forEach { row ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                ) {
                    Text(
                        row.label,
                        color = SecondaryText,
                        fontSize = 15.sp,

                    )

                    when(val content = row.content) {
                        is RowContentUI.Text -> {
                            Row() {
                                Text(
                                    content.value,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )

                                if (content.subtitle != null) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        content.subtitle,
                                        fontSize = 13.sp,
                                        color = SecondaryText
                                    )
                                }
                            }
                        }

                        is RowContentUI.Lines -> {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                content.items.forEach { line ->
                                    var fontSize = 15
                                    var fontWeight = FontWeight.Medium

                                    if (line.contains("(hidden)")) {
                                        fontSize = 13
                                        fontWeight = FontWeight.Light
                                    }

                                    Text(
                                        line,
                                        fontWeight = fontWeight,
                                        fontSize = fontSize.sp,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        is RowContentUI.TypeBadges -> {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                content.types.forEach { type ->
                                    Text(
                                        type.replaceFirstChar { it.uppercase() },
                                        color = Color.White,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 15.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}