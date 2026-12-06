package com.xenon.mylibrary.theme

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.google.accompanist.systemuicontroller.rememberSystemUiController

enum class LayoutType {
    COVER, SMALL, COMPACT, MEDIUM, EXPANDED
}

val AppBarExpandableMinHeight = 460.dp

fun isAppBarExpandable(
    layoutType: LayoutType,
    isLandscape: Boolean,
    isCompactDevice: Boolean,
    appHeight: Dp,
    minExpandedHeight: Dp = AppBarExpandableMinHeight,
): Boolean = when (layoutType) {
    LayoutType.COVER -> false
    LayoutType.SMALL -> false
    LayoutType.COMPACT -> !isLandscape && !isCompactDevice && appHeight >= minExpandedHeight
    LayoutType.MEDIUM -> true
    LayoutType.EXPANDED -> true
}

@Suppress("unused")
@Composable
fun ScreenEnvironment(
    themePreference: Int,
    coverTheme: Boolean,
    blackedOutModeEnabled: Boolean,
    useDynamicColor: Boolean = true,
    coverTokens: CoverTokens = DefaultCoverTokens,
    content: @Composable (layoutType: LayoutType, isLandscape: Boolean) -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val screenWidth = this.maxWidth
        val screenHeight = this.maxHeight
        val dimensionForLayout = if (isLandscape) screenHeight else screenWidth

        val layoutType = resolveLayoutType(dimensionForLayout, coverTheme)
        val isCoverMode = layoutType == LayoutType.COVER

        val appIsDarkTheme = when {
            isCoverMode -> true
            else -> when (themePreference) {
                0 -> false
                1 -> true
                else -> isSystemInDarkTheme()
            }
        }

        XenonTheme(
            darkTheme = appIsDarkTheme,
            useBlackedOutDarkTheme = appIsDarkTheme && blackedOutModeEnabled,
            isCoverMode = isCoverMode,
            dynamicColor = useDynamicColor,
        ) {
            @Suppress("DEPRECATION") val systemUiController = rememberSystemUiController()
            val view = LocalView.current

            val darkIconsForSystemBars = !isCoverMode && !appIsDarkTheme

            if (!view.isInEditMode) {
                SideEffect {
                    systemUiController.setStatusBarColor(
                        color = Color.Transparent, darkIcons = darkIconsForSystemBars
                    )
                    systemUiController.setNavigationBarColor(
                        color = Color.Transparent,
                        darkIcons = darkIconsForSystemBars,
                        navigationBarContrastEnforced = false
                    )
                }
            }

            ProvideCoverMode(isCoverMode = isCoverMode, coverTokens = coverTokens) {
                content(layoutType, isLandscape)
            }
        }
    }
}
