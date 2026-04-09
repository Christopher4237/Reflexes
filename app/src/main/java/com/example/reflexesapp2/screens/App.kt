package com.example.reflexesapp2.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.reflexesapp2.R
import com.example.reflexesapp2.misc.Colours
import com.example.reflexesapp2.misc.Shapes
import com.example.reflexesapp2.viewModel.ReflexesViewModel
import kotlinx.coroutines.delay

enum class AppScreens(@StringRes val title: Int) {
    Home(title = R.string.home),
    Game(title = R.string.game),
    Settings(title = R.string.settings)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    currentScreen: AppScreens,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
) {
    TopAppBar(
        title = {
            Text(
                stringResource(id = currentScreen.title)
            )
        },
        navigationIcon = {
            if(canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(id = R.string.back)
                    )

                }
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    reflexesViewModel: ReflexesViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = AppScreens.valueOf(
        backStackEntry?.destination?.route ?: AppScreens.Home.name
    )

    Scaffold(
        topBar = {
            AppBar(
                currentScreen = currentScreen,
                canNavigateBack = currentScreen != AppScreens.Home,
                navigateUp = {
                    if(currentScreen != AppScreens.Home) {
                        navController.navigate(AppScreens.Home.name)
                    }
                }
            )
        }
    ) {

        val reflexesUiState by reflexesViewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = AppScreens.Home.name,
            modifier = Modifier.padding(it)
        ) {
            composable(
                route = AppScreens.Home.name
            ) {
                HomePage(
                    onClickGame = {
                        navController.navigate(AppScreens.Game.name)
                        reflexesViewModel.getInitialTime()
                    },
                    onClickSettings = {
                        navController.navigate(AppScreens.Settings.name)
                    }
                )
            }
            composable(
                route = AppScreens.Game.name
            ) {
                val totalGameTime = 105L * 1000L

                var currentGameTime by remember {
                    mutableStateOf(totalGameTime)
                }

                val isTimerRunning by remember {
                    mutableStateOf(true)
                }

                LaunchedEffect(key1 = currentGameTime, key2 = isTimerRunning) {
                    if(currentGameTime > 0 && isTimerRunning) {
                        delay(100L)
                        currentGameTime -= 100L
                    }
                }

                LaunchedEffect(key1 = reflexesUiState.circlesPresent) {
                    if(reflexesUiState.circlesPresent == 0) {
                        delay(2000)
                        //show = true
                        reflexesViewModel.addingCircle()
                    }
                }

                Timer(
                    currentGameTime = currentGameTime,
                    score = reflexesUiState.score,
                    circlesPresent = reflexesUiState.circlesPresent,
                    randomX = reflexesUiState.generateRandomX.toFloat(),
                    randomY = reflexesUiState.generateRandomY.toFloat(),
                    circleTapped = {
                        reflexesViewModel.circleTapped()
                    },
                    circlesShown = reflexesUiState.circlesShown,
                    badClick = {
                        reflexesViewModel.badClick()
                    },
                    timeToReact = reflexesUiState.timeToReact
                )
            }
            composable(
                route = AppScreens.Settings.name
            ) {

                val colorIndex = (0..7).toList()

                val shapeIndex = (0..7).toList()

                val colorList = Colours.colours

                val shapes = Shapes.shape


                val color = remember {
                    mutableStateListOf(colorList.values.indexOf(reflexesUiState.colorSelected))
                }

                val sliderPosition = remember {
                    mutableStateListOf(reflexesUiState.circleSize)
                }

                val shapeState = remember {
                    mutableStateListOf(shapes.keys.indexOf(reflexesUiState.circleShape))
                }

                val shapeValue = remember {
                    mutableStateListOf(reflexesUiState.circleShape)
                }

                val updateShape: (Int) -> Unit  = remember(shapes) {
                    {
                        shapeState[0] = it
                        shapeValue[0] = shapes.keys.elementAt(it)
                        reflexesUiState.circleShape = shapes.keys.elementAt(it)
                    }
                }

                val circleColor = remember {
                    mutableStateListOf(reflexesUiState.colorSelected)
                }

                val updateColor: (Int) -> Unit = remember(colorList) {
                    {
                        color[0] = it
                        circleColor[0] = colorList.values.elementAt(it)
                        reflexesUiState.colorSelected = colorList.values.elementAt(it)
                    }
                }

                val updateCircleSize: (Float) -> Unit = remember(sliderPosition) {
                    {
                        sliderPosition[0] = it
                        reflexesUiState.circleSize = it
                    }
                }

                SettingsPage(
                    data = colorIndex,
                    colorState = color,
                    onClick = updateColor,
                    textList = colorList.keys,
                    onClickSave = {
                        navController.navigate(AppScreens.Home.name)
                    },
                    sliderPosition = sliderPosition,
                    updateCircleSize = updateCircleSize,
                    circleColor = circleColor,
                    shapesData = shapeIndex,
                    shapeState = shapeState,
                    updateShape = updateShape,
                    shapeTextList = shapes.keys,
                    shapeisCircle = shapes.keys.indexOf(reflexesUiState.circleShape) == 0,
                    numVertices = shapes.values.elementAt(shapeState[0])
                )
            }
        }
    }




}






