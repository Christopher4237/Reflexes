package com.example.reflexesapp2.testing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.reflexesapp2.misc.offsetByPercent
import com.example.reflexesapp2.ui.theme.ReflexesApp2Theme
import kotlin.random.Random

@Composable
fun RandomNumberTesting() {

    val randomX = Random.nextFloat().toDouble()

    val randomY = Random.nextFloat().toDouble()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(start = 30.dp, top = 30.dp,
                end = 30.dp, bottom = 30.dp)
    ) {
        Column(
            modifier = Modifier
                .offsetByPercent(randomX, randomY)
                .background(color = Color.Red)
                .size(
                    width = 20.dp,
                    height = 20.dp
                )
        ) {}
    }
}

@Preview(showBackground = true)
@Composable
fun RandomNumberTestingPreview() {
    ReflexesApp2Theme {
        RandomNumberTesting()
    }
}