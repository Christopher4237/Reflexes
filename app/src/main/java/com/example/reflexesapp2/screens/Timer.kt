package com.example.reflexesapp2.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun Timer(
    score: Int,
    circlesPresent: Int,
    randomX: Float,
    randomY: Float,
    currentGameTime: Long,
    circleTapped: () -> Unit,
    badClick: () -> Unit,
    circlesShown: Int,
    timeToReact: Long,
    modifier: Modifier = Modifier
) {
    val totalTime = 0L

    var currentTime by remember {
        mutableStateOf(totalTime)
    }

    var inCountDown by remember {
        mutableStateOf(false)
    }

    inCountDown = currentTime < 5000L

    LaunchedEffect(key1 = currentTime) {
        delay(100L)
        currentTime += 100L
    }

    if(inCountDown) {
        CountDownTimer()
    } else {
        GameTimer(
            score = score,
            circlesPresent = circlesPresent,
            randomX = randomX,
            randomY = randomY,
            currentGameTime = currentGameTime,
            circleTapped = circleTapped,
            circlesShown = circlesShown,
            badClick = badClick,
            timeToReact = timeToReact
        )
    }

}