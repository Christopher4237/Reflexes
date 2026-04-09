package com.example.reflexesapp2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.toPath
import com.example.reflexesapp2.misc.Colours
import com.example.reflexesapp2.misc.Shapes

@Composable
fun SettingsPage(
    data: List<Int>,
    shapesData: List<Int>,
    colorState: SnapshotStateList<Int>,
    shapeState: SnapshotStateList<Int>,
    sliderPosition: SnapshotStateList<Float>,
    updateCircleSize: (Float) -> Unit,
    onClick: (Int) -> Unit,
    updateShape: (Int) -> Unit,
    onClickSave: () -> Unit,
    textList: Set<String>,
    shapeTextList: Set<String>,
    circleColor: SnapshotStateList<Color>,
    shapeisCircle: Boolean,
    numVertices: Int,
    modifier: Modifier = Modifier
) {

    /*
    val shapeIndex = (0..7).toList()
    val shapes = Shapes.shape

    val shapeState = remember {
        mutableStateListOf(shapes.values.indexOf(reflexesUiState.circleShape))
    }

    val shapeValue = remember {
        mutableStateListOf(reflexesUiState.circleShape)
    }

    val updateShape: (Int) -> Unit  = remember(shapes) {
        {
            shapeState[0] = it
            shapeValue[0] = shapes.values.elementAt(it)
            reflexesUiState.circleShape = shapes.values.elementAt(it)
        }
    }
     */


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(
            top = 20.dp, start = 20.dp,
            end = 20.dp, bottom = 20.dp
        )
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(
                top = 20.dp, start = 20.dp,
                end = 20.dp, bottom = 20.dp
            )
        ) {
            Text(
                text = "Circle color:"
            )
            Spacer(
                modifier = Modifier.height(10.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(1.dp)
            ) {
                items(data) { item ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (colorState[0] == item),
                            onClick = {
                                onClick(item)
                            }
                        )
                        Text(
                            text = textList.elementAt(item)
                        )
                    }
                }
            }
            Spacer(
                modifier = Modifier.height(10.dp)
            )
            Text(
                text = "Circle size:"
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                top = 20.dp, start = 20.dp,
                end = 20.dp, bottom = 20.dp
            )
        ) {
            Slider(
                value = sliderPosition[0],
                onValueChange = updateCircleSize,
                valueRange = 10f..50f,
                steps = 19,
                modifier = Modifier.weight(0.75f)
            )
            Text(
                text = sliderPosition[0].toInt().toString()
            )
        }
        Text(
            text = "Circle shape:"
        )
        Spacer(
            modifier = Modifier.height(10.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(1.dp)
        ) {
            items(shapesData) {item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (shapeState[0] == item),
                        onClick = {
                            updateShape(item)
                        }
                    )
                    Text(
                        text = shapeTextList.elementAt(item)
                    )
                }
            }
        }
        Spacer(
            modifier = Modifier.height(10.dp)
        )
        if(shapeisCircle) {
            Column(
                modifier = Modifier
                    .size(
                        height = sliderPosition[0].dp,
                        width = sliderPosition[0].dp
                    )
                    .background(
                        color = circleColor[0],
                        shape = CircleShape
                    )
            ) {}
        } else {
            Column(
                modifier = Modifier
                    .size(
                        height = sliderPosition[0].dp,
                        width = sliderPosition[0].dp
                    )
                    .drawWithCache {
                        val roundedPolygon = RoundedPolygon(
                            numVertices = numVertices,
                            radius = size.minDimension / 2,
                            centerX = size.width / 2,
                            centerY = size.height / 2
                        )
                        val roundedPolygonPath = roundedPolygon.toPath().asComposePath()
                        onDrawBehind {
                            drawPath(roundedPolygonPath, color = circleColor[0])
                        }
                    }
            ) {}
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(
                top = 20.dp, start = 20.dp,
                end = 20.dp, bottom = 20.dp
            )
        ) {
            Button(
                onClick = onClickSave
            ) {
                Text(
                    text = "Save"
                )
            }
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
fun SettingsPagePreview() {
    SettingsPage(
        data = listOf(),
        onClick = {},
        colorState = mutableStateOf(5),
        textList = Colours.colours.keys,
        onClickSave = {},
        sliderPosition = listOf(5.0),

    )
}
 */