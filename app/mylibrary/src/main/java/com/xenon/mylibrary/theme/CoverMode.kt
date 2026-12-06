package com.xenon.mylibrary.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xenon.mylibrary.res.LocalSettingsDefaults
import com.xenon.mylibrary.res.SettingsDefaults
import com.xenon.mylibrary.values.MediumLargeCornerRadius
import com.xenon.mylibrary.values.MediumPadding
import com.xenon.mylibrary.values.NoSpacing

@Immutable
data class CoverTokens(
    val screenBackgroundColor: Color = Color.Black,
    val contentBackgroundColor: Color = Color.Black,
    val contentColor: Color = Color.White,
    val subtitleColor: Color = Color.White.copy(alpha = 0.7f),
    val surfaceColor: Color = Color.Black,
    val contentHorizontalPadding: Dp = NoSpacing,
    val contentTopPadding: Dp = MediumPadding,
    val contentBottomPadding: Dp = MediumPadding,
)

val DefaultCoverTokens = CoverTokens()

val LocalCoverTokens = staticCompositionLocalOf { DefaultCoverTokens }

val coverTokens: CoverTokens
    @Composable @ReadOnlyComposable get() = LocalCoverTokens.current

val LocalCoverMode = staticCompositionLocalOf { false }

@Composable
@ReadOnlyComposable
fun <T> coverValue(normal: T, cover: T): T =
    if (LocalCoverMode.current) cover else normal

@Composable
fun ProvideCoverMode(
    isCoverMode: Boolean,
    coverTokens: CoverTokens = DefaultCoverTokens,
    settingsDefaultsCover: SettingsDefaults = coverSettingsDefaults(coverTokens),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalCoverMode provides isCoverMode,
        LocalCoverTokens provides coverTokens,
        LocalSettingsDefaults provides settingsDefaultsCover,
    ) {
        content()
    }
}

fun coverSettingsDefaults(coverTokens: CoverTokens = DefaultCoverTokens): SettingsDefaults =
    SettingsDefaults(
        tileBackgroundColorCover = coverTokens.contentBackgroundColor,
        tileContentColorCover = coverTokens.contentColor,
        tileSubtitleColorCover = coverTokens.subtitleColor,
        descriptionColorCover = coverTokens.subtitleColor,
        tileShapeOverrideCover = RoundedCornerShape(MediumLargeCornerRadius),
        tileHorizontalPaddingCover = MediumPadding,
        tileVerticalPaddingCover = MediumPadding,
        containerPaddingCover = MediumPadding,
    )

fun resolveLayoutType(dimensionForLayout: Dp, coverTheme: Boolean): LayoutType = when {
    coverTheme -> LayoutType.COVER
    dimensionForLayout < 320.dp -> LayoutType.SMALL
    dimensionForLayout < 600.dp -> LayoutType.COMPACT
    dimensionForLayout < 840.dp -> LayoutType.MEDIUM
    else -> LayoutType.EXPANDED
}
