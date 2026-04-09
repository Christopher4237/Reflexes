package com.example.reflexesapp2.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.reflexesapp2.uiState.ReflexesUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.exp
import kotlin.random.Random

class ReflexesViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(ReflexesUiState())

    val uiState: StateFlow<ReflexesUiState> = _uiState.asStateFlow()

    init {
        resetGame()
    }

    fun resetGame() {
        _uiState.value = ReflexesUiState(
            circlesShown = 0,
            circlesPresent = 0,
            score = 0,
            generateRandomX = Random.nextFloat().toDouble(),
            generateRandomY = Random.nextFloat().toDouble()
        )
    }

    fun badClick() {
        _uiState.update {
            it.copy(
                score = _uiState.value.score.minus(1000)
            )
        }
    }

    fun circleTapped() {
        if (_uiState.value.circlesShown == 1) {
            _uiState.update {
                it.copy(
                    circlesPresent = _uiState.value.circlesPresent.minus(1),
                    gameTimeInMillis = System.currentTimeMillis()
                )
            }
            _uiState.update {
                it.copy(
                    timeToReact = _uiState.value.gameTimeInMillis - _uiState.value.initialGameTimeInMillis - 6000
                )
            }
            _uiState.update {
                it.copy(
                    score = _uiState.value.score.plus((5000*exp(((_uiState.value.timeToReact.toDouble()/1000)*(-1)).toFloat())).toInt())
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    circlesPresent = _uiState.value.circlesPresent.minus(1),
                    gameTimeInMillis = System.currentTimeMillis()
                )
            }
            _uiState.update {
                it.copy(
                    timeToReact = _uiState.value.gameTimeInMillis - _uiState.value.timeCircleAdded
                )
            }
            _uiState.update {
                it.copy(
                    score = _uiState.value.score.plus((5000*exp(((_uiState.value.timeToReact.toDouble()/1000)*(-1)).toFloat())).toInt())
                )
            }
        }
    }

    fun addingCircle() {
        _uiState.update {
            it.copy(
                circlesShown = _uiState.value.circlesShown.plus(1),
                circlesPresent = _uiState.value.circlesPresent.plus(1),
                generateRandomX = Random.nextFloat().toDouble(),
                generateRandomY = Random.nextFloat().toDouble(),
                timeCircleAdded = System.currentTimeMillis()
            )
        }
    }

    fun getInitialTime() {
        _uiState.update {
            it.copy(
                initialGameTimeInMillis = System.currentTimeMillis()
            )
        }
    }

}