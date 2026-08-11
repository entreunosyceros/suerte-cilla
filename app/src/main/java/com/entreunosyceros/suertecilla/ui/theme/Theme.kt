package com.entreunosyceros.suertecilla.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Forest = Color(0xFF0F2A24)
val ForestMid = Color(0xFF1B4D3E)
val Leaf = Color(0xFF2E8B6E)
val Gold = Color(0xFFE8B84A)
val Cream = Color(0xFFFFF8F0)
val BingoRed = Color(0xFFC62828)
val SoftMist = Color(0xFFD7E8E1)
val Sky = Color(0xFFE8F2FF)
val SkyMid = Color(0xFFD0E4FF)
val Navy = Color(0xFF123A6B)

private val DarkColors = darkColorScheme(
    primary = Gold,
    onPrimary = Forest,
    secondary = Leaf,
    onSecondary = Cream,
    background = Forest,
    onBackground = Cream,
    surface = ForestMid,
    onSurface = Cream,
    surfaceVariant = Color(0xFF244A3F),
    onSurfaceVariant = SoftMist,
    error = BingoRed,
    onError = Cream
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF1E6BFF),
    onPrimary = Color.White,
    secondary = Gold,
    onSecondary = Navy,
    background = Sky,
    onBackground = Navy,
    surface = Color.White,
    onSurface = Navy,
    surfaceVariant = SkyMid,
    onSurfaceVariant = Color(0xFF3A5678),
    error = BingoRed,
    onError = Color.White
)

private val AppTypography = androidx.compose.material3.Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 48.sp,
        lineHeight = 52.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
)

@Composable
fun SuerteCillaTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
