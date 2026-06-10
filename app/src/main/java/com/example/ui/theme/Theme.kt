package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = DivineGold,
    secondary = Saffron,
    tertiary = SaffronLight,
    background = DeepCosmicBlue,
    surface = DeepSurfaceBlue,
    onPrimary = DeepCosmicBlue,
    onSecondary = DeepCosmicBlue,
    onBackground = Color.White,
    onSurface = TextDarkGold
  )

private val LightColorScheme =
  lightColorScheme(
    primary = DarkBlueWeb,
    secondary = Saffron,
    tertiary = DivineGold,
    background = LightCreamBackground,
    surface = Color(0xFFFCF8F2),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextLight,
    onSurface = TextLight
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color to maintain our highly branded, divine, premium visual theme
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
