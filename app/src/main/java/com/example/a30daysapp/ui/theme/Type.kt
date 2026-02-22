package com.example.a30daysapp.ui.theme

import com.example.a30daysapp.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Orbitron for big titles
val Orbitron = FontFamily(
    Font(R.font.orbitron, FontWeight.Normal),
)

// Pixelify Sans for Minecraft-style text
val Pixelify = FontFamily(
    Font(R.font.pixelify, FontWeight.Normal),
)

val AppTypography = Typography(

    // App title / large headers
    headlineLarge = TextStyle(
        fontFamily = Orbitron,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp
    ),

    // Tip titles
    titleMedium = TextStyle(
        fontFamily = Pixelify,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp
    ),

    // Description text
    bodyMedium = TextStyle(
        fontFamily = Pixelify,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 20.sp
    )
)