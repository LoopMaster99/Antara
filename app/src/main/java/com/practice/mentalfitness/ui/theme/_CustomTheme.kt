package com.practice.mentalfitness.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PrimaryColor = Color(0xFF03396C)         // Deep blue
val PrimaryVariantColor = Color(0xFF005B96)  // Mid-tone blue
val SecondaryColor = Color(0xFF6497B1)       // Light blue
val BackgroundColor = Color(0xFFB3CDE0)      // Soft blue-gray
val SurfaceColor = Color(0xFFE0F7FA)         // Light aqua blue for cards
val AccentColor = Color(0xFFFFA726)          // Warm orange for accents
val SecondaryAccentColor = Color(0xFFFFD54F) // Light yellow for secondary accents
val TextPrimaryColor = Color(0xFF011F4B)     // Darkest blue for text
val TextSecondaryColor = Color(0xFF03396C)   // Slightly lighter dark blue for subtitles


val lightColorsScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = PrimaryVariantColor,
    secondary = SecondaryColor,
    background = BackgroundColor,
    surface = SurfaceColor,
    onBackground = TextPrimaryColor,
    onSurface = TextSecondaryColor,
    error = Color.Red,
    onError = Color.White
)
val darkColorsScheme = darkColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = PrimaryVariantColor,
    secondary = SecondaryColor,
    background = SecondaryColor, // Dark background
    surface = Color(0xFF333333),    // Dark surface color
    onBackground = Color.White,
    onSurface = Color.White,
    error = Color.Red,
    onError = Color.White
)

val customTypography = Typography(
    headlineLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp
    ),
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp
    ),
    bodyLarge = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Normal
    ),
    bodyMedium = TextStyle(
        fontSize = 16.sp
    ),
    labelMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Light
    )
)

val Shapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

@Composable
fun CustomTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) darkColorsScheme else lightColorsScheme
    MaterialTheme(
        colorScheme = colors,
        typography = customTypography,
        shapes = Shapes,
        content = content
    )
}