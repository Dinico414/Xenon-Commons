@file:Suppress("unused")

package com.xenon.mylibrary.res

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwitchColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.xenon.mylibrary.theme.coverValue
import com.xenon.mylibrary.values.ExtraLargerCornerRadius
import com.xenon.mylibrary.values.LargerPadding
import com.xenon.mylibrary.values.LargestSpacing
import com.xenon.mylibrary.values.MediumLargeCornerRadius
import com.xenon.mylibrary.values.MediumPadding
import com.xenon.mylibrary.values.MediumSpacing
import com.xenon.mylibrary.values.NoCornerRadius
import com.xenon.mylibrary.values.NoSpacing
import com.xenon.mylibrary.values.SmallMediumCornerRadius
import com.xenon.mylibrary.values.SmallerSpacing

@Immutable
data class SettingsDefaults(
    // --- group corner radii ---
    val innerGroupRadius: Dp = SmallMediumCornerRadius,
    val innerGroupRadiusCover: Dp = NoCornerRadius,
    val outerGroupRadius: Dp = ExtraLargerCornerRadius,
    val outerGroupRadiusCover: Dp = NoCornerRadius,

    // --- group spacing (used between tiles resp. between groups) ---
    val innerGroupSpacing: Dp = SmallerSpacing,
    val innerGroupSpacingCover: Dp = NoSpacing,
    val outerGroupSpacing: Dp = LargestSpacing,
    val outerGroupSpacingCover: Dp = MediumSpacing,

    // --- tile colours ---
    val tileBackgroundColor: Color = Color.Unspecified,
    val tileBackgroundColorCover: Color = Color.Black,
    val tileContentColor: Color = Color.Unspecified,
    val tileContentColorCover: Color = Color.White,
    val tileSubtitleColor: Color = Color.Unspecified,
    val tileSubtitleColorCover: Color = Color.White.copy(alpha = 0.7f),
    val descriptionColor: Color = Color.Unspecified,
    val descriptionColorCover: Color = Color.White.copy(alpha = 0.7f),

    // --- tile shape / padding ---
    val tileShapeOverride: Shape? = null,
    val tileShapeOverrideCover: Shape? = RoundedCornerShape(MediumLargeCornerRadius),
    val tileHorizontalPadding: Dp = LargerPadding,
    val tileHorizontalPaddingCover: Dp = MediumPadding,
    val tileVerticalPadding: Dp = LargerPadding,
    val tileVerticalPaddingCover: Dp = MediumPadding,

    // --- container / header ---
    val containerPadding: Dp = LargerPadding,
    val containerPaddingCover: Dp = MediumPadding,
    val descriptionBottomPadding: Dp = LargerPadding,
    val descriptionBottomPaddingCover: Dp = MediumPadding,

    // --- grouping behaviour ---
    val useGroupStyling: Boolean = true,
    val useGroupStylingCover: Boolean = false,

    // --- switch tinting ---
    val switchColorsOverride: SwitchColors? = null,
)

val LocalSettingsDefaults = staticCompositionLocalOf { SettingsDefaults() }

@Composable
fun SettingsDefaults(
    defaults: SettingsDefaults = SettingsDefaults(),
    content: @Composable () -> Unit,
) {
    androidx.compose.runtime.CompositionLocalProvider(
        LocalSettingsDefaults provides defaults,
        content = content,
    )
}

@Immutable
data class ResolvedSettingsDefaults(
    val innerGroupRadius: Dp,
    val outerGroupRadius: Dp,
    val innerGroupSpacing: Dp,
    val outerGroupSpacing: Dp,
    val tileBackgroundColor: Color,
    val tileContentColor: Color,
    val tileSubtitleColor: Color,
    val descriptionColor: Color,
    val tileShapeOverride: Shape?,
    val tileHorizontalPadding: Dp,
    val tileVerticalPadding: Dp,
    val containerPadding: Dp,
    val descriptionBottomPadding: Dp,
    val useGroupStyling: Boolean,
    val switchColorsOverride: SwitchColors?,
)

@Composable
@ReadOnlyComposable
fun SettingsDefaults.resolved(): ResolvedSettingsDefaults {
    val colorScheme = MaterialTheme.colorScheme
    fun resolveTheme(color: Color, themeDefault: Color) =
        if (color == Color.Unspecified) themeDefault else color

    return ResolvedSettingsDefaults(
        innerGroupRadius = coverValue(innerGroupRadius, innerGroupRadiusCover),
        outerGroupRadius = coverValue(outerGroupRadius, outerGroupRadiusCover),
        innerGroupSpacing = coverValue(innerGroupSpacing, innerGroupSpacingCover),
        outerGroupSpacing = coverValue(outerGroupSpacing, outerGroupSpacingCover),
        tileBackgroundColor = resolveTheme(
            coverValue(tileBackgroundColor, tileBackgroundColorCover),
            colorScheme.surfaceBright
        ),
        tileContentColor = resolveTheme(
            coverValue(tileContentColor, tileContentColorCover),
            colorScheme.onSurface
        ),
        tileSubtitleColor = resolveTheme(
            coverValue(tileSubtitleColor, tileSubtitleColorCover),
            colorScheme.onSurfaceVariant
        ),
        descriptionColor = resolveTheme(
            coverValue(descriptionColor, descriptionColorCover),
            colorScheme.onSurfaceVariant
        ),
        tileShapeOverride = coverValue(tileShapeOverride, tileShapeOverrideCover),
        tileHorizontalPadding = coverValue(tileHorizontalPadding, tileHorizontalPaddingCover),
        tileVerticalPadding = coverValue(tileVerticalPadding, tileVerticalPaddingCover),
        containerPadding = coverValue(containerPadding, containerPaddingCover),
        descriptionBottomPadding =
            coverValue(descriptionBottomPadding, descriptionBottomPaddingCover),
        useGroupStyling = coverValue(useGroupStyling, useGroupStylingCover),
        switchColorsOverride = switchColorsOverride,
    )
}
