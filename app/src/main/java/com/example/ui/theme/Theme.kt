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
    primary = RichGold,
    onPrimary = PureWhite,
    primaryContainer = GoldBackgroundLight,
    onPrimaryContainer = DeepGold,
    secondary = DeepGold,
    onSecondary = NearBlackText,
    secondaryContainer = OffWhite,
    onSecondaryContainer = NearBlackText,
    tertiary = BrightGold,
    onTertiary = PureWhite,
    background = OffWhite,
    onBackground = NearBlackText,
    surface = PureWhite,
    onSurface = NearBlackText,
    surfaceVariant = OffWhite,
    onSurfaceVariant = SecondaryText,
    outline = GlassBorderColor,
    outlineVariant = GlassBorderColorStrong,
    error = ErrorRed
  )

private val LightColorScheme =
  lightColorScheme(
    primary = RichGold,
    onPrimary = PureWhite,
    primaryContainer = GoldBackgroundLight,
    onPrimaryContainer = DeepGold,
    secondary = DeepGold,
    onSecondary = NearBlackText,
    secondaryContainer = OffWhite,
    onSecondaryContainer = NearBlackText,
    tertiary = BrightGold,
    onTertiary = PureWhite,
    background = PureWhite,
    onBackground = NearBlackText,
    surface = OffWhite,
    onSurface = NearBlackText,
    surfaceVariant = OffWhite,
    onSurfaceVariant = SecondaryText,
    outline = GlassBorderColor,
    outlineVariant = GlassBorderColorStrong,
    error = ErrorRed
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Enforce light-luxury by default for true White & Gold glow
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = LightColorScheme // Force beautiful, shimmering Light Glassmorphism always
  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
