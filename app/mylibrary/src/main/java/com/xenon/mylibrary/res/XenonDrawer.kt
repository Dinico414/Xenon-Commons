package com.xenon.mylibrary.res

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.focusTarget
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.xenon.mylibrary.LocalPinnedDrawerFraction
import com.xenon.mylibrary.theme.QuicksandTitleVariable
import com.xenon.mylibrary.values.ExtraBigCornerRadius
import com.xenon.mylibrary.values.ExtraLargePadding
import com.xenon.mylibrary.values.LargeIconSize
import com.xenon.mylibrary.values.LargerPadding
import com.xenon.mylibrary.values.MediumElevation
import com.xenon.mylibrary.values.MediumLargeCornerRadius
import com.xenon.mylibrary.values.MediumLargeIconSize
import com.xenon.mylibrary.values.NoCornerRadius
import com.xenon.mylibrary.values.NoElevation
import com.xenon.mylibrary.values.NoPadding
import com.xenon.mylibrary.values.SmallerSmallStroke
import com.xenon.mylibrary.values.SmallestStroke

val LocalXenonDrawerCollapsed = compositionLocalOf { false }

@Suppress("unused")
@Composable
fun XenonDrawer(
    title: String,
    profilePictureUrl: String? = null,
    isSignedIn: Boolean = false,
    noAccIcon: Painter,
    backgroundColor: Color = colorScheme.surfaceContainerHigh,
    profilePicDesc: String? = null,
    hasBottomContent: Boolean = false,
    bottomContent: (@Composable ColumnScope.() -> Unit)? = null,
    contentManagesScrolling: Boolean = false,
    floating: Boolean = true,
    collapsable: Boolean = false,
    isCollapsed: Boolean = false,
    isExpandedWidth: Boolean = false,
    isLargeScreenLayout: Boolean = false,
    mainContextFont: FontFamily = QuicksandTitleVariable,
    subContextFont: FontFamily? = null,
    drawerState: DrawerState? = null,
    content: @Composable (scrollState: ScrollState?) -> Unit
) {
    val layoutDirection = LocalLayoutDirection.current
    val safeDrawingInsets = WindowInsets.safeDrawing.asPaddingValues()

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(drawerState?.targetValue, drawerState?.isOpen) {
        if (drawerState != null && (!drawerState.isOpen || drawerState.targetValue == DrawerValue.Closed)) {
            focusManager.clearFocus()
            keyboardController?.hide()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            focusManager.clearFocus()
            keyboardController?.hide()
        }
    }

    val cardFraction = if (floating) 1f - LocalPinnedDrawerFraction.current else 0f

    val floatingStartPadding =
        if (safeDrawingInsets.calculateStartPadding(layoutDirection) > NoPadding) NoPadding else LargerPadding
    val floatingTopPadding =
        if (safeDrawingInsets.calculateTopPadding() > NoPadding) NoPadding else LargerPadding
    val floatingBottomPadding =
        if (safeDrawingInsets.calculateBottomPadding() > NoPadding) NoPadding else LargerPadding

    val startPadding = androidx.compose.ui.unit.lerp(NoPadding, floatingStartPadding, cardFraction)
    val topPadding = androidx.compose.ui.unit.lerp(NoPadding, floatingTopPadding, cardFraction)
    val bottomPadding = androidx.compose.ui.unit.lerp(NoPadding, floatingBottomPadding, cardFraction)

    val animatedContainerColor = androidx.compose.ui.graphics.lerp(
        colorScheme.surfaceDim,
        backgroundColor,
        cardFraction
    )
    val animatedCornerRadius = androidx.compose.ui.unit.lerp(
        NoCornerRadius,
        MediumLargeCornerRadius,
        cardFraction
    )
    val animatedEndCornerRadius = androidx.compose.ui.unit.lerp(
        NoCornerRadius,
        ExtraBigCornerRadius,
        cardFraction
    )
    val animatedElevation = androidx.compose.ui.unit.lerp(
        NoElevation,
        MediumElevation,
        cardFraction
    )
    val animatedTailSpacer = androidx.compose.ui.unit.lerp(
        LargerPadding,
        ExtraLargePadding,
        cardFraction
    )

    val targetWidth = if (collapsable && isCollapsed) 80.dp else 360.dp
    val animatedWidth by animateDpAsState(
        targetValue = targetWidth,
        animationSpec = tween(300),
        label = "drawerWidth"
    )

    val safeAreaBleedColor = androidx.compose.ui.graphics.lerp(
        colorScheme.surfaceDim,
        Color.Transparent,
        cardFraction
    )

    val innerContent = @Composable {
        Box(
            modifier = Modifier
                .focusTarget()
                .fillMaxSize()
                .background(safeAreaBleedColor)
        ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(
                    WindowInsets.safeDrawing.only(
                        if (isLargeScreenLayout) {
                            WindowInsetsSides.Start + WindowInsetsSides.Top + WindowInsetsSides.Bottom
                        } else {
                            WindowInsetsSides.Vertical + WindowInsetsSides.Horizontal
                        }
                    )
                )
                .padding(start = startPadding, top = topPadding, bottom = bottomPadding)

                .shadow(
                    elevation = animatedElevation,
                    shape = RoundedCornerShape(
                        topStart = animatedCornerRadius,
                        bottomStart = animatedCornerRadius,
                        topEnd = animatedEndCornerRadius,
                        bottomEnd = animatedEndCornerRadius
                    ),
                    clip = false,
                )
                .clip(
                    RoundedCornerShape(
                        topStart = animatedCornerRadius,
                        bottomStart = animatedCornerRadius,
                        topEnd = animatedEndCornerRadius,
                        bottomEnd = animatedEndCornerRadius
                    )
                )
                .background(animatedContainerColor)
        ) {
            Column(Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ExtraLargePadding)
                        .padding(top = ExtraLargePadding)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = ExtraLargePadding)
                    ) {
                        AnimatedVisibility(
                            visible = !(collapsable && isCollapsed),
                            enter = fadeIn(animationSpec = tween(300)) + expandHorizontally(animationSpec = tween(300)),
                            exit = fadeOut(animationSpec = tween(300)) + shrinkHorizontally(animationSpec = tween(300)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = mainContextFont, color = colorScheme.onSurface
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (isSignedIn || profilePictureUrl != null) {
                            val googleAccountAlpha = if (isLargeScreenLayout) 0f else (1f - LocalPinnedDrawerFraction.current).coerceIn(0f, 1f)
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.alpha(googleAccountAlpha)
                            ) {
                                GoogleProfilBorder(
                                    isSignedIn = isSignedIn,
                                    modifier = Modifier.size(LargeIconSize),
                                    strokeWidth = SmallerSmallStroke
                                )
                                GoogleProfilePicture(
                                    noAccIcon = noAccIcon,
                                    profilePictureUrl = profilePictureUrl,
                                    contentDescription = profilePicDesc ?: "",
                                    modifier = Modifier.size(MediumLargeIconSize)
                                )
                            }
                        }
                    }
                    HorizontalDivider(thickness = SmallestStroke, color = colorScheme.outlineVariant)
                }
                if (contentManagesScrolling) {
                    Box(modifier = Modifier.weight(1f)) {
                        content(null)
                    }
                } else {
                    val scrollState = rememberScrollState()
                    val isAtBottom by remember {
                        derivedStateOf { scrollState.value >= scrollState.maxValue - 8 }
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        Column(
                            modifier = Modifier
                                .verticalScroll(scrollState)
                                .fillMaxWidth()
                                .padding(horizontal = ExtraLargePadding)
                        ) {
                            content(scrollState)
                        }
                        val showDivider = !hasBottomContent && !isAtBottom
                        HorizontalDivider(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = ExtraLargePadding)
                                .alpha(if (showDivider) 1f else 0f),
                            thickness = SmallestStroke,
                            color = colorScheme.outlineVariant
                        )
                    }
                }
                if (hasBottomContent) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = ExtraLargePadding),
                        thickness = SmallestStroke,
                        color = colorScheme.outlineVariant
                    )
                }
                bottomContent?.let { bottom ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ExtraLargePadding)
                            .padding(top = ExtraLargePadding)
                    ) {
                        bottom()
                    }
                }
                Spacer(Modifier.height(animatedTailSpacer))
            }
        }
        }
    }

    CompositionLocalProvider(LocalXenonDrawerCollapsed provides (collapsable && isCollapsed)) {
        Box(
            modifier = Modifier
                .then(if (collapsable) Modifier.width(animatedWidth) else Modifier)
                .fillMaxHeight()
                .focusTarget()
        ) {
            innerContent()
        }
    }
}