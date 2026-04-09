package com.example.reflexesapp2.uiState

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.example.reflexesapp2.misc.Colours
import com.example.reflexesapp2.misc.Shapes



data class ReflexesUiState(
    val circlesShown: Int = 0,
    val score: Int = 0,
    val generateRandomX: Double = 0.00,
    val generateRandomY: Double = 0.00,
    val circlesPresent: Int = 0,
    val gameTimeInMillis: Long = 0,
    val initialGameTimeInMillis: Long = 0,
    val timeCircleAdded: Long = 0,
    val timeToReact: Long = 0,
    var colorSelected: Color = Colours.colours.values.elementAt(1),
    var circleSize: Float = 20F,
    var circleShape: String = Shapes.shape.keys.elementAt(0)
)