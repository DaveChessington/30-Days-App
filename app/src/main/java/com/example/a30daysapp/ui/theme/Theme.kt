package com.example.a30daysapp.ui.theme


import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MinecraftDarkColorScheme = darkColorScheme(
    primary = GrassGreen,
    secondary = DiamondBlue,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = DarkStone,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun _30DaysAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MinecraftDarkColorScheme,
        typography = AppTypography,
        shapes = Shapes(
            small = androidx.compose.foundation.shape.RoundedCornerShape(4),
            medium = androidx.compose.foundation.shape.RoundedCornerShape(8),
            large = androidx.compose.foundation.shape.RoundedCornerShape(0) // blocky feel
        ),
        content = content
    )
}