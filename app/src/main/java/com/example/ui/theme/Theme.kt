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

private val DarkColorScheme = darkColorScheme(
    primary = SophisticatedPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF7F1D1D), // Deep dark red
    onPrimaryContainer = Color(0xFFFECACA),
    secondary = SophisticatedSecondary,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF431407),
    onSecondaryContainer = Color(0xFFFFEDD5),
    tertiary = SophisticatedTertiary,
    onTertiary = Color.Black,
    background = SophisticatedDarkBg,
    onBackground = Color(0xFFF8FAFC), // high-contrast light slate text
    surface = SophisticatedSurface,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = SophisticatedSurfaceVariant,
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = ZincBorderColor
)

private val LightColorScheme = darkColorScheme( // Map Light theme to use Sophisticated Dark scheme for continuous dark branding
    primary = SophisticatedPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF7F1D1D),
    onPrimaryContainer = Color(0xFFFECACA),
    secondary = SophisticatedSecondary,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF431407),
    onSecondaryContainer = Color(0xFFFFEDD5),
    tertiary = SophisticatedTertiary,
    onTertiary = Color.Black,
    background = SophisticatedDarkBg,
    onBackground = Color(0xFFF8FAFC),
    surface = SophisticatedSurface,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = SophisticatedSurfaceVariant,
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = ZincBorderColor
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Set to false for a more cohesive, custom crimson/gold-branded experience:
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
