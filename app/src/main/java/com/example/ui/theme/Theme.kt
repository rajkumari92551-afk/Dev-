package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.model.ThemeMode

@Immutable
data class LiquidGlassColors(
    val isDark: Boolean,
    val glassSurface: Color,
    val glassSurfaceStrong: Color,
    val glassBorderTop: Color,
    val glassBorderBottom: Color,
    val glassSheen: Color,
    val orbBlue: Color,
    val orbPurple: Color,
    val orbCyan: Color,
    val primaryAccent: Color,
    val secondaryAccent: Color,
    val subtleDivider: Color,
    val incomingBubble: Color,
    val highGlassIntensity: Boolean = true
)

val LocalLiquidGlassColors = staticCompositionLocalOf {
    LiquidGlassColors(
        isDark = false,
        glassSurface = FrostCardLight,
        glassSurfaceStrong = FrostElevatedLight,
        glassBorderTop = GlassBorderLightTop,
        glassBorderBottom = GlassBorderLightBottom,
        glassSheen = Color.White.copy(alpha = 0.55f),
        orbBlue = Color(0xFF93C5FD),
        orbPurple = Color(0xFFD8B4FE),
        orbCyan = Color(0xFFA5F3FC),
        primaryAccent = CobaltBlue,
        secondaryAccent = ElectricViolet,
        subtleDivider = Color(0x1F2563EB),
        incomingBubble = Color(0xD9FFFFFF)
    )
}

private val LightColorScheme = lightColorScheme(
    primary = CobaltBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDBEAFE),
    onPrimaryContainer = Color(0xFF1E3A8A),
    secondary = ElectricViolet,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDE9FE),
    onSecondaryContainer = Color(0xFF4C1D95),
    tertiary = SkyCyan,
    onTertiary = Color(0xFF082F49),
    background = FrostCanvasLight,
    onBackground = InkPrimaryLight,
    surface = FrostSurfaceLight,
    onSurface = InkPrimaryLight,
    surfaceVariant = Color(0xFFE8EEFF),
    onSurfaceVariant = InkSecondaryLight,
    outline = Color(0xFFCBD5E1),
    error = LikeRose,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF60A5FA),
    onPrimary = Color(0xFF08142E),
    primaryContainer = Color(0xFF1E3A8A),
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary = Color(0xFFC084FC),
    onSecondary = Color(0xFF210B3B),
    secondaryContainer = Color(0xFF4C1D95),
    onSecondaryContainer = Color(0xFFF3E8FF),
    tertiary = SkyCyan,
    onTertiary = Color(0xFF062033),
    background = ObsidianCanvasDark,
    onBackground = InkPrimaryDark,
    surface = ObsidianSurfaceDark,
    onSurface = InkPrimaryDark,
    surfaceVariant = Color(0xFF17223B),
    onSurfaceVariant = InkSecondaryDark,
    outline = Color(0xFF334155),
    error = Color(0xFFFB7185),
    onError = Color(0xFF3B0814)
)

@Composable
fun DevSocialTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    highGlassIntensity: Boolean = true,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val glassColors = if (darkTheme) {
        LiquidGlassColors(
            isDark = true,
            glassSurface = if (highGlassIntensity) Color(0x9E131D38) else Color(0xD9131D38),
            glassSurfaceStrong = if (highGlassIntensity) Color(0xC7182342) else Color(0xEB182342),
            glassBorderTop = GlassBorderDarkTop,
            glassBorderBottom = GlassBorderDarkBottom,
            glassSheen = Color.White.copy(alpha = 0.14f),
            orbBlue = Color(0xFF1D4ED8),
            orbPurple = Color(0xFF6D28D9),
            orbCyan = Color(0xFF0284C7),
            primaryAccent = Color(0xFF60A5FA),
            secondaryAccent = Color(0xFFA855F7),
            subtleDivider = Color(0x3360A5FA),
            incomingBubble = Color(0xCC1E293B),
            highGlassIntensity = highGlassIntensity
        )
    } else {
        LiquidGlassColors(
            isDark = false,
            glassSurface = if (highGlassIntensity) Color(0xADFFFFFF) else Color(0xEBFFFFFF),
            glassSurfaceStrong = if (highGlassIntensity) Color(0xD9FFFFFF) else Color(0xF5FFFFFF),
            glassBorderTop = GlassBorderLightTop,
            glassBorderBottom = GlassBorderLightBottom,
            glassSheen = Color.White.copy(alpha = 0.72f),
            orbBlue = Color(0xFF93C5FD),
            orbPurple = Color(0xFFD8B4FE),
            orbCyan = Color(0xFFA5F3FC),
            primaryAccent = CobaltBlue,
            secondaryAccent = ElectricViolet,
            subtleDivider = Color(0x1F2563EB),
            incomingBubble = Color(0xE6FFFFFF),
            highGlassIntensity = highGlassIntensity
        )
    }

    CompositionLocalProvider(LocalLiquidGlassColors provides glassColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = DevSocialTypography,
            content = content
        )
    }
}
