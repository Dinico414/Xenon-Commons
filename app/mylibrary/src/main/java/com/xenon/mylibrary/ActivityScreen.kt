package com.xenon.mylibrary

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.xenon.mylibrary.res.ToolbarSlot
import com.xenon.mylibrary.theme.QuicksandTitleVariable
import com.xenon.mylibrary.theme.coverValue
import com.xenon.mylibrary.values.ExtraBigCornerRadius
import com.xenon.mylibrary.values.FullCornerRadius
import com.xenon.mylibrary.values.HugeBiggerSpacing
import com.xenon.mylibrary.values.HugerSpacing
import com.xenon.mylibrary.values.LargestPadding
import com.xenon.mylibrary.values.MediumPadding
import com.xenon.mylibrary.values.NoCornerRadius
import com.xenon.mylibrary.values.NoSpacing
import com.xenon.mylibrary.values.SmallButtonSize
import com.xenon.mylibrary.values.SmallPadding
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import androidx.compose.ui.util.lerp as floatLerp

private val SnackbarMaxWidth: Dp = 560.dp

@Suppress("unused")
@Composable
fun ActivityScreen(
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    flexModel: String? = "FlexTopAppBar",
    titleText: String = "",
    hasNavigationIconExtraContent: Boolean = false,
    navigationIcon: (@Composable () -> Unit)? = null,
    onNavigationIconClick: (() -> Unit)? = null,
    navigationIconExtraContent: @Composable RowScope.() -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    collapsedAppBarTextColor: Color = MaterialTheme.colorScheme.onSurface,
    collapsedAppBarTextColorCover: Color = Color.White,
    expandedAppBarTextColor: Color = MaterialTheme.colorScheme.primary,
    expandedAppBarTextColorCover: Color = Color.White,
    appBarNavigationIconContentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    appBarNavigationIconContentColorCover: Color = Color.White,
    appBarActionIconContentColor: Color = MaterialTheme.colorScheme.onSurface,
    appBarActionIconContentColorCover: Color = Color.White,
    screenBackgroundColor: Color = MaterialTheme.colorScheme.surfaceDim,
    screenBackgroundColorCover: Color = Color.Black,
    contentBackgroundColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    contentBackgroundColorCover: Color = Color.Black,
    expandedContainerColor: Color = MaterialTheme.colorScheme.surfaceDim,
    expandedContainerColorCover: Color = Color.Black,
    collapsedContainerColor: Color = MaterialTheme.colorScheme.surfaceDim,
    collapsedContainerColorCover: Color = Color.Black,
    contentCornerRadius: Dp = ExtraBigCornerRadius,
    contentCornerRadiusCover: Dp = NoCornerRadius,
    navigationIconStartPadding: Dp = SmallPadding,
    navigationIconStartPaddingCover: Dp = MediumPadding,
    navigationIconPadding: Dp = SmallPadding,
    navigationIconPaddingCover: Dp = MediumPadding,
    navigationIconSpacing: Dp = SmallPadding,
    navigationIconSpacingCover: Dp = NoSpacing,
    collapsedByDefault: Boolean = false,
    collapsedHeight: Dp = HugerSpacing,
    expandedHeight: Dp = LocalConfiguration.current.screenHeightDp.dp.times(0.3f),
    expandable: Boolean = true,
    expandableCover: Boolean = false,
    expand: Boolean = false,
    headerContent: @Composable (fraction: Float) -> Unit = {},
    isLargeScreenLayout: Boolean = false,
    mainContextFont: FontFamily = QuicksandTitleVariable,
    subContextFont: FontFamily? = null,
    drawerState: AdaptiveDrawerState = rememberAdaptiveDrawerState(),
    drawerMode: DrawerMode? = null,
    pinDrawerByDefaultOnWideScreens: Boolean = true,
    drawerWidth: Dp = 360.dp,
    isSpannedMode: Boolean? = null,
    spannedHingeGap: Dp? = null,
    drawerContent: (@Composable (mode: DrawerMode) -> Unit)? = null,
    onNavigationIconToggleOverride: (() -> Unit)? = null,
    isNavigationTapDisabled: Boolean = false,
    allowDrawerPinning: Boolean = true,
    rightSliverContent: (@Composable () -> Unit)? = null,
    rightSliverWidth: Dp = 80.dp,
    bottomBar: (@Composable () -> Unit)? = null,
    snackbarHost: (@Composable () -> Unit)? = null,
    overlayContent: (@Composable () -> Unit)? = null,
    isOverlayDisabled: Boolean = false,
    sheetOpen: Boolean = false,
    toolbar: (@Composable (slot: ToolbarSlot) -> Unit)? = null,
    spannedToolbar: (@Composable () -> Unit)? = null,
    useVerticalToolbar: Boolean? = null,
    railWidth: Dp = 72.dp,
    drawerHazeEnabled: Boolean = true,
    content: @Composable (PaddingValues) -> Unit,
    dialogs: @Composable () -> Unit = {},
) {
    val resolvedCollapsedAppBarTextColor =
        coverValue(collapsedAppBarTextColor, collapsedAppBarTextColorCover)
    val resolvedExpandedAppBarTextColor =
        coverValue(expandedAppBarTextColor, expandedAppBarTextColorCover)
    val resolvedAppBarNavigationIconContentColor =
        coverValue(appBarNavigationIconContentColor, appBarNavigationIconContentColorCover)
    val resolvedAppBarActionIconContentColor =
        coverValue(appBarActionIconContentColor, appBarActionIconContentColorCover)
    val resolvedScreenBackgroundColor =
        coverValue(screenBackgroundColor, screenBackgroundColorCover)
    val resolvedContentBackgroundColor =
        coverValue(contentBackgroundColor, contentBackgroundColorCover)
    val resolvedExpandedContainerColor =
        coverValue(expandedContainerColor, expandedContainerColorCover)
    val resolvedCollapsedContainerColor =
        coverValue(collapsedContainerColor, collapsedContainerColorCover)
    val resolvedContentCornerRadius =
        coverValue(contentCornerRadius, contentCornerRadiusCover)
    val resolvedNavigationIconStartPadding =
        coverValue(navigationIconStartPadding, navigationIconStartPaddingCover)
    val resolvedNavigationIconPadding =
        coverValue(navigationIconPadding, navigationIconPaddingCover)
    val resolvedNavigationIconSpacing =
        coverValue(navigationIconSpacing, navigationIconSpacingCover)
    val resolvedExpandable = coverValue(expandable, expandableCover)

    val deviceConfig = com.xenon.mylibrary.theme.LocalDeviceConfig.current
    val activeSpanned = isSpannedMode ?: deviceConfig.isSpannedMode
    val activeHingeGap = spannedHingeGap ?: deviceConfig.hingeGapDp
    val haptic = LocalHapticFeedback.current

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val hasDrawer = drawerContent != null
        val isWideScreen = activeSpanned || isLargeScreenLayout || (maxWidth >= DrawerDockedBreakpoint)
        val isHugeScreen = maxWidth >= DrawerAlwaysPinnedBreakpoint

        // --- Toolbar hosting -------------------------------------------------------------
        val configurationForOrientation = LocalConfiguration.current
        val isLandscapeWindow =
            configurationForOrientation.orientation == Configuration.ORIENTATION_LANDSCAPE
        val railAllowed = !deviceConfig.isSurfaceDuo
        val effectiveUseVerticalToolbar = railAllowed && (useVerticalToolbar
            ?: (isLandscapeWindow && maxWidth >= DrawerDockedBreakpoint))
        val hostedBottomBar: (@Composable () -> Unit)? = when {
            activeSpanned && spannedToolbar != null -> spannedToolbar
            toolbar == null -> bottomBar
            effectiveUseVerticalToolbar -> { { toolbar(ToolbarSlot.SearchBarOnly) } }
            else -> { { toolbar(ToolbarSlot.Both) } }
        }
        val hostedRightSliverSource: (@Composable () -> Unit)? = when {
            toolbar == null -> rightSliverContent
            effectiveUseVerticalToolbar -> { { toolbar(ToolbarSlot.RailOnly) } }
            else -> null
        }
        val railIsShown = hostedRightSliverSource != null && effectiveUseVerticalToolbar
        val effectiveRightSliverWidth =
            if (railIsShown) railWidth else rightSliverWidth
        val effectiveRightSliver =
            if (isWideScreen && railIsShown) hostedRightSliverSource else null
        val layoutDirectionForInsets =
            androidx.compose.ui.platform.LocalLayoutDirection.current
        val safeDrawingInsetsForBar = WindowInsets.safeDrawing.asPaddingValues()
        val safeStartInset = safeDrawingInsetsForBar.calculateStartPadding(layoutDirectionForInsets)
        val safeEndInset = safeDrawingInsetsForBar.calculateEndPadding(layoutDirectionForInsets)
        val scope = rememberCoroutineScope()
        val canPin = hasDrawer && isWideScreen && allowDrawerPinning

        // Keyed on `canPin` (not `rememberSaveable`) so the "apply the default presentation once"
        // logic re-runs whenever the window crosses the pinning breakpoint — e.g. rotating
        // portrait -> landscape must re-apply the pinned default instead of staying overlay.
        var didApplyDefaultPresentation by remember(canPin) { mutableStateOf(false) }

        val spannedSplit = hasDrawer && activeSpanned && drawerMode == null && allowDrawerPinning
        val lockDrawerOpen = hasDrawer && isHugeScreen && !activeSpanned && drawerMode == null &&
            onNavigationIconToggleOverride == null
        val shouldPinInitially = when {
            drawerMode != null -> false
            spannedSplit -> true
            canPin -> pinDrawerByDefaultOnWideScreens
            else -> false
        }

        // Snaps rather than animates: `allowDrawerPinning` changes because the *layout* changed
        // (e.g. a Surface Duo span state), not because the user dismissed the drawer.
        LaunchedEffect(allowDrawerPinning) {
            if (!allowDrawerPinning && drawerState.isPinned) {
                drawerState.clearPinnedImmediately()
            }
        }

        SideEffect {
            drawerState.alwaysPinned = lockDrawerOpen
        }

        LaunchedEffect(canPin, shouldPinInitially, drawerMode) {
            if (shouldPinInitially && !didApplyDefaultPresentation) {
                drawerState.snapPinned()
                didApplyDefaultPresentation = true
            }
        }

        val isDrawerLockedOpen = lockDrawerOpen || drawerState.isLockedPinned
        val hasDrawerToggle = drawerContent != null || onNavigationIconClick != null ||
            onNavigationIconToggleOverride != null
        val tapDisabled = isNavigationTapDisabled || drawerState.isPinned || isOverlayDisabled

        val onToggleDrawer: (() -> Unit)? = when {
            onNavigationIconClick != null -> onNavigationIconClick
            tapDisabled -> null
            drawerContent != null -> {
                {
                    scope.launch {
                        if (drawerState.isOpen && !drawerState.isOverlay) {
                            drawerState.showOverlay()
                        } else {
                            drawerState.toggleAdaptive()
                        }
                    }
                }
            }
            else -> null
        }
        val onPinDrawer: (() -> Unit)? = when {
            onNavigationIconToggleOverride != null -> onNavigationIconToggleOverride
            canPin -> { { scope.launch { drawerState.togglePinned() } } }
            else -> null
        }

        val navigationIconSlot = @Composable {
            if (!isDrawerLockedOpen || hasNavigationIconExtraContent) {
                val interactionSource = remember { MutableInteractionSource() }
                val hasIconContent = navigationIcon != null ||
                    hasNavigationIconExtraContent ||
                    (hasDrawerToggle && drawerContent == null)
                val boxModifier = Modifier
                    .defaultMinSize(minWidth = SmallButtonSize)
                    .then(
                        if (hasIconContent) {
                            Modifier
                                .clip(RoundedCornerShape(FullCornerRadius))
                                .background(MaterialTheme.colorScheme.surfaceContainerHighest)
                        } else {
                            Modifier
                        }
                    )
                    .then(
                        if (onToggleDrawer != null || onPinDrawer != null) {
                            Modifier.combinedClickable(
                                onClick = { onToggleDrawer?.invoke() },
                                onLongClick = if (onPinDrawer != null) {
                                    {
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onPinDrawer.invoke()
                                    }
                                } else {
                                    null
                                },
                                role = Role.Button,
                                interactionSource = interactionSource,
                                indication = ripple(bounded = true),
                            )
                        } else {
                            Modifier
                        }
                    )

                Box(
                    modifier = Modifier.width(HugeBiggerSpacing),
                    contentAlignment = Alignment.Center
                ) {
                    Box(modifier = boxModifier, contentAlignment = Alignment.Center) {
                        CompositionLocalProvider(LocalContentColor provides resolvedAppBarNavigationIconContentColor) {
                            Row(
                                modifier = Modifier
                                    .padding(start = resolvedNavigationIconStartPadding, end = resolvedNavigationIconPadding)
                                    .padding(vertical = resolvedNavigationIconPadding),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(resolvedNavigationIconSpacing),
                            ) {
                                if (!isDrawerLockedOpen) {
                                    if (navigationIcon != null) {
                                        navigationIcon()
                                    } else if (hasDrawerToggle) {
                                        Icon(
                                            imageVector = Icons.Rounded.Menu,
                                            contentDescription = if (canPin) {
                                                "Navigation drawer. Long press to pin."
                                            } else {
                                                "Navigation drawer"
                                            },
                                            tint = resolvedAppBarNavigationIconContentColor,
                                        )
                                    }
                                }
                                if (hasNavigationIconExtraContent) {
                                    navigationIconExtraContent()
                                }
                            }
                        }
                    }
                }
            }
        }

        val screenFor: @Composable (wide: Boolean, pinnedFraction: Float) -> Unit = { wide, pinnedFraction ->
            val contentLeftInset = 1f - pinnedFraction
            val barEndInset = if (effectiveRightSliver != null) {
                effectiveRightSliverWidth + safeEndInset
            } else {
                safeEndInset
            }
            val barHorizontalInsets = PaddingValues(
                start = safeStartInset * contentLeftInset,
                end = barEndInset,
            )
            when (flexModel) {
                "FlexTopAppBar" -> FlexTopAppBar(
                    collapsedHeight = collapsedHeight,
                    expandedHeight = expandedHeight,
                    collapsedByDefault = collapsedByDefault,
                    expandable = resolvedExpandable,
                    title = { fraction ->
                        Text(
                            text = titleText,
                            fontFamily = mainContextFont,
                            color = lerp(resolvedExpandedAppBarTextColor, resolvedCollapsedAppBarTextColor, fraction),
                            fontSize = floatLerp(32F, 22F, fraction).sp,
                        fontWeight = FontWeight(floatLerp(700F, 100F, fraction).roundToInt()),
                        )
                    },
                    navigationIcon = navigationIconSlot,
                    actions = actions,
                    titleAlignment = if (onToggleDrawer == null && !hasNavigationIconExtraContent) {
                        Alignment.Center
                    } else {
                        Alignment.CenterStart
                    },
                    collapsedContainerColor = resolvedScreenBackgroundColor,
                    expandedContainerColor = resolvedScreenBackgroundColor,
                    navigationIconContentColor = resolvedAppBarNavigationIconContentColor,
                    actionIconContentColor = resolvedAppBarActionIconContentColor,
                    mainContextFont = mainContextFont,
                    horizontalInsets = barHorizontalInsets,
                    modifier = modifier,
                ) { padding ->
                    SharedScreenContent(
                        modifier = contentModifier,
                        paddingValuesFromAppBar = padding,
                        screenBackgroundColor = resolvedScreenBackgroundColor,
                        contentBackgroundColor = resolvedContentBackgroundColor,
                        contentCornerRadius = resolvedContentCornerRadius,
                        rightSliverContent = effectiveRightSliver,
                        rightSliverWidth = effectiveRightSliverWidth,
                        leftInsetFraction = contentLeftInset,
                        snackbarHost = snackbarHost,
                        content = content,
                        dialogs = dialogs,
                    )
                }

                "FlexTopContainer" -> FlexTopContainer(
                    horizontalInsets = barHorizontalInsets,
                    modifier = modifier,
                    collapsedHeight = collapsedHeight,
                    expandedHeight = expandedHeight,
                    collapsedByDefault = collapsedByDefault,
                    expandable = resolvedExpandable,
                    expandedContainerColor = resolvedScreenBackgroundColor,
                    collapsedContainerColor = resolvedScreenBackgroundColor,
                    headerContent = headerContent,
                ) { padding ->
                    SharedScreenContent(
                        modifier = contentModifier,
                        paddingValuesFromAppBar = padding,
                        screenBackgroundColor = resolvedScreenBackgroundColor,
                        contentBackgroundColor = resolvedContentBackgroundColor,
                        contentCornerRadius = resolvedContentCornerRadius,
                        rightSliverContent = effectiveRightSliver,
                        rightSliverWidth = effectiveRightSliverWidth,
                        leftInsetFraction = contentLeftInset,
                        snackbarHost = snackbarHost,
                        content = content,
                        dialogs = dialogs,
                    )
                }

                "TopContainer" -> TopContainer(
                    modifier = modifier.padding(barHorizontalInsets),
                    collapsedHeight = collapsedHeight,
                    expandedHeight = expandedHeight,
                    expand = expand,
                    expandedContainerColor = resolvedExpandedContainerColor,
                    collapsedContainerColor = resolvedCollapsedContainerColor,
                    headerContent = headerContent,
                ) { padding ->
                    SharedScreenContent(
                        modifier = contentModifier,
                        paddingValuesFromAppBar = padding,
                        screenBackgroundColor = resolvedScreenBackgroundColor,
                        contentBackgroundColor = resolvedContentBackgroundColor,
                        contentCornerRadius = resolvedContentCornerRadius,
                        rightSliverContent = effectiveRightSliver,
                        rightSliverWidth = effectiveRightSliverWidth,
                        leftInsetFraction = contentLeftInset,
                        snackbarHost = snackbarHost,
                        content = content,
                        dialogs = dialogs,
                    )
                }
            }
        }

        if (drawerContent == null) {
            screenFor(isLargeScreenLayout, 0f)
        } else {
            val contentIsWide = if (drawerMode == null) {
                isLargeScreenLayout && drawerState.isPinned
            } else {
                isLargeScreenLayout && drawerMode == DrawerMode.Pinned
            }
            val contentSpansBothPanels = activeSpanned && !drawerState.isPinned

            CompositionLocalProvider(
                LocalContentSpansBothPanels provides contentSpansBothPanels
            ) {
                AdaptiveDrawerLayout(
                    mode = drawerMode,
                    state = drawerState,
                    drawerWidth = drawerWidth,
                    isSpannedMode = activeSpanned,
                    spannedHingeGap = activeHingeGap,
                    bottomBar = hostedBottomBar,
                    overlayContent = overlayContent,
                    isOverlayDisabled = isOverlayDisabled || sheetOpen,
                    drawerHazeEnabled = drawerHazeEnabled,
                    drawerContent = drawerContent,
                    content = { screenFor(contentIsWide, drawerState.pinFraction) },
                )
            }
        }
    }
}

@Composable
private fun SharedScreenContent(
    modifier: Modifier,
    paddingValuesFromAppBar: PaddingValues,
    screenBackgroundColor: Color,
    contentBackgroundColor: Color,
    contentCornerRadius: Dp,
    rightSliverContent: (@Composable () -> Unit)?,
    rightSliverWidth: Dp,
    leftInsetFraction: Float = 1f,
    snackbarHost: (@Composable () -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit,
    dialogs: @Composable () -> Unit,
) {
    val layoutDirection = androidx.compose.ui.platform.LocalLayoutDirection.current
    val safeDrawing = WindowInsets.safeDrawing.asPaddingValues()
    val safeStart = safeDrawing.calculateStartPadding(layoutDirection)
    val safeEnd = safeDrawing.calculateEndPadding(layoutDirection)
    val hasSliver = rightSliverContent != null
    val safeBottom = safeDrawing.calculateBottomPadding()
    val bottomBarClearance = LocalBottomBarClearance.current.value
    val snackbarBottomPadding =
        safeBottom + LargestPadding + bottomBarClearance

    val contentPadding = PaddingValues(
        start = paddingValuesFromAppBar.calculateStartPadding(layoutDirection),
        top = paddingValuesFromAppBar.calculateTopPadding(),
        end = paddingValuesFromAppBar.calculateEndPadding(layoutDirection),
        bottom = max(safeBottom, bottomBarClearance),
    )

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBackgroundColor)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(top = paddingValuesFromAppBar.calculateTopPadding())
                .padding(
                    start = safeStart * leftInsetFraction,
                    end = if (hasSliver) 0.dp else safeEnd,
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(modifier)
                    .clip(RoundedCornerShape(topStart = contentCornerRadius, topEnd = contentCornerRadius))
                    .background(contentBackgroundColor)
            ) {
                content(contentPadding)
                snackbarHost?.let { host ->
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(
                                start = LargestPadding,
                                end = LargestPadding,
                                bottom = snackbarBottomPadding,
                            )
                            .widthIn(max = SnackbarMaxWidth)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.BottomCenter,
                    ) {
                        host()
                    }
                }
            }
        }

        if (rightSliverContent != null) {
            Box(
                modifier = Modifier
                    .width(rightSliverWidth + safeEnd)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center,
            ) {
                rightSliverContent()
            }
        }
    }
    dialogs()
}
