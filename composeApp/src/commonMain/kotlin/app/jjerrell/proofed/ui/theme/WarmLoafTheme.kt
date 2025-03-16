package app.jjerrell.proofed.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Color Palette (Bread-Inspired)
val CreamyBeige = Color(0xFFF5F0E1)
val GoldenBrown = Color(0xFFC9A35F)
val LightBrown = Color(0xFFE0C298)
val DarkBrown = Color(0xFF7A5C38)
val CrustBrown = Color(0xFF5C402A)
val SoftGrey = Color(0xFFD3D3D3)

// Light Color Scheme
val WarmLoafLightColorScheme =
    lightColorScheme(
        primary = GoldenBrown,
        onPrimary = Color.White,
        primaryContainer = LightBrown,
        onPrimaryContainer = DarkBrown,
        secondary = LightBrown,
        onSecondary = DarkBrown,
        secondaryContainer = CreamyBeige,
        onSecondaryContainer = DarkBrown,
        tertiary = CrustBrown,
        onTertiary = Color.White,
        tertiaryContainer = LightBrown,
        onTertiaryContainer = Color.White,
        background = CreamyBeige,
        onBackground = DarkBrown,
        surface = CreamyBeige,
        onSurface = DarkBrown,
        surfaceVariant = SoftGrey,
        onSurfaceVariant = DarkBrown,
        outline = DarkBrown
    )

// Dark Color Scheme
val WarmLoafDarkColorScheme =
    darkColorScheme(
        primary = LightBrown,
        onPrimary = DarkBrown,
        primaryContainer = DarkBrown,
        onPrimaryContainer = CreamyBeige,
        secondary = GoldenBrown,
        onSecondary = DarkBrown,
        secondaryContainer = CrustBrown,
        onSecondaryContainer = CreamyBeige,
        tertiary = CreamyBeige,
        onTertiary = DarkBrown,
        tertiaryContainer = DarkBrown,
        onTertiaryContainer = Color.White,
        background = DarkBrown,
        onBackground = CreamyBeige,
        surface = DarkBrown,
        onSurface = CreamyBeige,
        surfaceVariant = CrustBrown,
        onSurfaceVariant = CreamyBeige,
        outline = CreamyBeige
    )

// Typography (Comforting and Readable)
val WarmLoafTypography =
    Typography(
        displayLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Light,
                fontSize = 57.sp,
                lineHeight = 64.sp,
                letterSpacing = (-0.25).sp
            ),
        displayMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Light,
                fontSize = 45.sp,
                lineHeight = 52.sp,
                letterSpacing = 0.sp
            ),
        displaySmall =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 36.sp,
                lineHeight = 44.sp,
                letterSpacing = 0.sp
            ),
        headlineLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 32.sp,
                lineHeight = 40.sp,
                letterSpacing = 0.sp
            ),
        headlineMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 28.sp,
                lineHeight = 36.sp,
                letterSpacing = 0.sp
            ),
        headlineSmall =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp,
                lineHeight = 32.sp,
                letterSpacing = 0.sp
            ),
        titleLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                letterSpacing = 0.sp
            ),
        titleMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.1.sp
            ),
        titleSmall =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.1.sp
            ),
        bodyLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp
            ),
        bodyMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.25.sp
            ),
        bodySmall =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.4.sp
            ),
        labelLarge =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.1.sp
            ),
        labelMedium =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.5.sp
            ),
        labelSmall =
            TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.5.sp
            )
    )

// Theme Composable
@Composable
fun WarmLoafTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colorScheme =
        if (darkTheme) {
            WarmLoafDarkColorScheme
        } else {
            WarmLoafLightColorScheme
        }

    MaterialTheme(colorScheme = colorScheme, typography = WarmLoafTypography, content = content)
}
