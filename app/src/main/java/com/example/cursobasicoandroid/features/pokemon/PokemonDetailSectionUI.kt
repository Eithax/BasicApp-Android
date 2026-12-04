package com.example.cursobasicoandroid.features.pokemon


data class PokemonDetailSectionUI(
    val title: String,
    val rows: List<InfoRowUI>
)

data class InfoRowUI(
    val label: String,
    val content: RowContentUI
)

sealed interface RowContentUI {
    data class Text(
        val value: String,
        val subtitle: String? = null
    ): RowContentUI

    data class Lines(
        val items: List<String>
    ): RowContentUI

    data class TypeBadges(
        val types: List<String>
    ): RowContentUI
}