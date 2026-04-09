package com.example.reflexesapp2.screens

import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomePage(
    onClickGame: () -> Unit,
    onClickSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = onClickGame
        ) {
            Text(
                text = "Start Game"
            )
        }
        Spacer(
            modifier = Modifier.padding(20.dp)
        )
        Button(
            onClick = onClickSettings
        ) {
            Text(
                text = "Settings"
            )
        }
    }
}