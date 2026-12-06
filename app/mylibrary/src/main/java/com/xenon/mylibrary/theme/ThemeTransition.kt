package com.xenon.mylibrary.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

data class ThemeTransitionSpec(
    val durationMillis: Int = 400,
    val easing: Easing = FastOutSlowInEasing,
) {
    val animates: Boolean = durationMillis > 0

    companion object {
        val None = ThemeTransitionSpec(durationMillis = 0)
    }
}

val DefaultThemeTransition = ThemeTransitionSpec()

@Composable
fun animateColorScheme(
    target: ColorScheme,
    spec: ThemeTransitionSpec = DefaultThemeTransition,
): ColorScheme {
    if (!spec.animates) return target
    val s = tween<Color>(spec.durationMillis, easing = spec.easing)

    return target.copy(
        primary = animateColorAsState(target.primary, s, label = "primary").value,
        onPrimary = animateColorAsState(target.onPrimary, s, label = "onPrimary").value,
        primaryContainer =
            animateColorAsState(target.primaryContainer, s, label = "primaryContainer").value,
        onPrimaryContainer =
            animateColorAsState(target.onPrimaryContainer, s, label = "onPrimaryContainer").value,
        inversePrimary =
            animateColorAsState(target.inversePrimary, s, label = "inversePrimary").value,

        secondary = animateColorAsState(target.secondary, s, label = "secondary").value,
        onSecondary = animateColorAsState(target.onSecondary, s, label = "onSecondary").value,
        secondaryContainer =
            animateColorAsState(target.secondaryContainer, s, label = "secondaryContainer").value,
        onSecondaryContainer =
            animateColorAsState(target.onSecondaryContainer, s, label = "onSecondaryContainer").value,

        tertiary = animateColorAsState(target.tertiary, s, label = "tertiary").value,
        onTertiary = animateColorAsState(target.onTertiary, s, label = "onTertiary").value,
        tertiaryContainer =
            animateColorAsState(target.tertiaryContainer, s, label = "tertiaryContainer").value,
        onTertiaryContainer =
            animateColorAsState(target.onTertiaryContainer, s, label = "onTertiaryContainer").value,

        background = animateColorAsState(target.background, s, label = "background").value,
        onBackground = animateColorAsState(target.onBackground, s, label = "onBackground").value,
        surface = animateColorAsState(target.surface, s, label = "surface").value,
        onSurface = animateColorAsState(target.onSurface, s, label = "onSurface").value,
        surfaceVariant = animateColorAsState(target.surfaceVariant, s, label = "surfaceVariant").value,
        onSurfaceVariant =
            animateColorAsState(target.onSurfaceVariant, s, label = "onSurfaceVariant").value,
        surfaceTint = animateColorAsState(target.surfaceTint, s, label = "surfaceTint").value,
        inverseSurface =
            animateColorAsState(target.inverseSurface, s, label = "inverseSurface").value,
        inverseOnSurface =
            animateColorAsState(target.inverseOnSurface, s, label = "inverseOnSurface").value,

        error = animateColorAsState(target.error, s, label = "error").value,
        onError = animateColorAsState(target.onError, s, label = "onError").value,
        errorContainer = animateColorAsState(target.errorContainer, s, label = "errorContainer").value,
        onErrorContainer =
            animateColorAsState(target.onErrorContainer, s, label = "onErrorContainer").value,

        outline = animateColorAsState(target.outline, s, label = "outline").value,
        outlineVariant = animateColorAsState(target.outlineVariant, s, label = "outlineVariant").value,
        scrim = animateColorAsState(target.scrim, s, label = "scrim").value,

        surfaceBright = animateColorAsState(target.surfaceBright, s, label = "surfaceBright").value,
        surfaceDim = animateColorAsState(target.surfaceDim, s, label = "surfaceDim").value,
        surfaceContainer =
            animateColorAsState(target.surfaceContainer, s, label = "surfaceContainer").value,
        surfaceContainerHigh =
            animateColorAsState(target.surfaceContainerHigh, s, label = "surfaceContainerHigh").value,
        surfaceContainerHighest = animateColorAsState(
            target.surfaceContainerHighest, s, label = "surfaceContainerHighest"
        ).value,
        surfaceContainerLow =
            animateColorAsState(target.surfaceContainerLow, s, label = "surfaceContainerLow").value,
        surfaceContainerLowest = animateColorAsState(
            target.surfaceContainerLowest, s, label = "surfaceContainerLowest"
        ).value,
    )
}

@Composable
fun animateThemeColors(
    target: List<Color>,
    spec: ThemeTransitionSpec = DefaultThemeTransition,
): List<Color> {
    if (!spec.animates) return target
    val s = tween<Color>(spec.durationMillis, easing = spec.easing)
    return target.mapIndexed { index, color ->
        animateColorAsState(color, s, label = "themeColor$index").value
    }
}