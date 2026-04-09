package com.example.reflexesapp2.misc

import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout

fun Modifier.offsetByPercent(percentageX: Double, percentageY: Double) = this.then(
    Modifier.layout { measurable, constraints ->
        val placeable = measurable.measure(constraints)
        layout(placeable.width, placeable.height) {
            placeable.placeRelative(
                x = (constraints.maxWidth * percentageX).toInt(),
                y = (constraints.maxHeight * percentageY).toInt()
            )
        }
    }
)