package dev.hmr.a30diasdefilosofia.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Dica(
    @param:StringRes
    val titleRes: Int,
    @param:StringRes
    val textRes: Int,
    @param:StringRes
    val descriptionRes: Int,
    @param:DrawableRes
    val imageRes: Int
)
