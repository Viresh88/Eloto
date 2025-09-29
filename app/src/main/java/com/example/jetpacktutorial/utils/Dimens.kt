package com.example.jetpackapplication.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.min

// A data holder for dimensions
data class Dimensions(
    val paddingSmall: Dp,
    val paddingMedium: Dp,
    val paddingLarge: Dp,
    val textSmall: Dp,
    val textMedium: Dp,
    val textLarge: Dp
)

// Provide default
val LocalDimens = staticCompositionLocalOf {
    Dimensions(
        paddingSmall = 4.dp,
        paddingMedium = 8.dp,
        paddingLarge = 16.dp,
        textSmall = 12.dp,
        textMedium = 16.dp,
        textLarge = 20.dp
    )
}

@Composable
fun provideDimensions(): Dimensions {
    val configuration = LocalConfiguration.current
    val context = LocalContext.current
    val screenWidthDp = configuration.screenWidthDp
    val screenHeightDp = configuration.screenHeightDp

    // Take smaller side for scaling (works both portrait & landscape)
    val baseSize = min(screenWidthDp, screenHeightDp)

    // Define a scaling factor compared to a "design baseline" (e.g., 360dp width)
    val scaleFactor = baseSize / 360f

    return Dimensions(
        paddingSmall = (4 * scaleFactor).dp,
        paddingMedium = (8 * scaleFactor).dp,
        paddingLarge = (16 * scaleFactor).dp,
        textSmall = (12 * scaleFactor).dp,
        textMedium = (16 * scaleFactor).dp,
        textLarge = (20 * scaleFactor).dp
    )
}

@Composable
fun MyAppTheme(content: @Composable () -> Unit) {
    val dimens = provideDimensions()

    CompositionLocalProvider(LocalDimens provides dimens) {
        content()
    }
}