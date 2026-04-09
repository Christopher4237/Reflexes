package com.example.reflexesapp2.testing

import androidx.compose.foundation.background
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.reflexesapp2.misc.offsetByPercent
import com.example.reflexesapp2.ui.theme.ReflexesApp2Theme

@Composable
fun GameTimerTesting(
    score: Int,
    modifier: Modifier = Modifier
) {

    /*
    val totalTime = 100L * 1000L

    var currentTime by remember {
        mutableStateOf(totalTime)
    }

    var isTimerRunning by remember {
        mutableStateOf(false)
    }

    var show by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(key1 = currentTime, key2 = isTimerRunning) {
        if(currentTime > 0 && isTimerRunning) {
            delay(100L)
            currentTime -= 100L
        }
    }
     */

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(start = 30.dp, top = 30.dp,
            end = 30.dp, bottom = 30.dp)
    ) {
        Row(
            modifier = Modifier.height(20.dp)
        ) {
            Text(
                text = "Score: $score"
            )
            Spacer(
                modifier = Modifier.weight(1f)
            )
            Text(
                //text = (currentTime / 1000L).toString()
                text = "100"
            )
        }
        Spacer(
            modifier = Modifier.height(30.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                /*
                .border(
                    width = 1.dp,
                    brush = Brush.linearGradient(),
                    shape = CircleShape
                )
                 */
        ) {
            //if (show) {
                Column(
                    modifier = Modifier
                        .offsetByPercent(1.00, 0.00)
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
                ) {}
            //}
        }
    }
}

    /*
    LaunchedEffect(key1 = Unit) {
        delay(5000)
        show = true
        delay(2000)
        show = false
    }
     */



@Preview(showBackground = true)
@Composable
fun GameTimerTestingPreview() {
    ReflexesApp2Theme {
        GameTimerTesting(score = 100)
    }
}