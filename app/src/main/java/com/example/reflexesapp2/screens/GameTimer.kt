package com.example.reflexesapp2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reflexesapp2.misc.offsetByPercent

@Composable
fun GameTimer(
    score: Int,
    circlesShown: Int,
    currentGameTime: Long,
    circlesPresent: Int,
    randomX: Float,
    randomY: Float,
    circleTapped: () -> Unit,
    badClick: () -> Unit,
    timeToReact: Long,
    modifier: Modifier = Modifier
) {

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(
                start = 30.dp, top = 30.dp,
                end = 30.dp, bottom = 30.dp
            )
    ) {
        Row(
            modifier = Modifier.height(20.dp)
        ) {
            Text(
                text = "Score: $score"
            )
            Spacer(
                modifier = Modifier.weight(0.5f)
            )
            Text(
                text = "Circles tapped: ${circlesShown -1}"
            )
            Spacer(
                modifier = Modifier.weight(0.5f)
            )
            Text(
                text = (currentGameTime / 1000L).toString()
            )
        }
        Spacer(
            modifier = Modifier.height(30.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable {
                    badClick()
                }
        ) {
            if (circlesPresent == 1) {
                Column(
                    modifier = Modifier
                        .offsetByPercent(randomX.toDouble(), randomY.toDouble())
                        .offset(
                            //should be half the circle size
                            x = (-25).dp,
                            //should be half the circle size
                            y = (-25).dp
                        )
                        .size(
                            width = 50.dp,
                            height = 50.dp
                        )
                        .background(
                            color = Color.Red,
                            shape = CircleShape
                        )
                        .alpha(1f)
                        .clickable {
                            /*
                            show = false
                            randomX = Random.nextFloat()
                            randomY = Random.nextFloat()
                             */
                            circleTapped()
                        }
                ) {}
                Column(
                    modifier = Modifier.height(20.dp)
                ) {
                    Row {
                        Text(
                            text = "$timeToReact" + "ms",
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}