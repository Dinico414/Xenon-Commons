@file:Suppress("unused", "KotlinConstantConditions")

package com.xenon.mylibrary.res

import android.annotation.SuppressLint
import android.os.Build
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalFloatingToolbar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.max
import com.xenon.mylibrary.LocalBottomBarClearance
import com.xenon.mylibrary.R
import com.xenon.mylibrary.values.DefaultFABSize
import com.xenon.mylibrary.values.ExtraBiggestSpacer
import com.xenon.mylibrary.values.ExtraLargerSpacing
import com.xenon.mylibrary.values.IconSizeExtraLarge
import com.xenon.mylibrary.values.LargestPadding
import com.xenon.mylibrary.values.MediumLargePadding
import com.xenon.mylibrary.values.MediumPadding
import com.xenon.mylibrary.values.MediumSpacer
import com.xenon.mylibrary.values.MediumSpacing
import com.xenon.mylibrary.values.NoElevation
import com.xenon.mylibrary.values.NoPadding
import com.xenon.mylibrary.values.NoSpacer
import com.xenon.mylibrary.values.NoSpacing
import com.xenon.mylibrary.values.SmallMediumSpacing
import com.xenon.mylibrary.values.SmallerElevation
import com.xenon.mylibrary.values.SmallestSpacing
import com.xenon.mylibrary.values.ToolBarHeight
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

data class ScrollState(
    val firstVisibleItemIndex: Int,
    val firstVisibleItemScrollOffset: Int,
    val isScrollInProgress: Boolean,
    val canScrollForward: Boolean,
)
private const val TextFieldAnimationDuration = 500

private const val CollapseDipFraction = 0.035f

private const val CollapseReboundFraction = 0.01f

private val ToolbarOvershootEasing = CubicBezierEasing(0.34f, 1.3f, 0.64f, 1f)


private fun toolbarWidthSpec(expanded: Boolean): FiniteAnimationSpec<Float> =
    tween(
        durationMillis = TextFieldAnimationDuration,
        easing = if (expanded) ToolbarOvershootEasing else FastOutSlowInEasing,
    )

@Composable
private fun rememberCollapseBounce(expanded: Boolean): Float {
    val dip = remember { Animatable(0f) }
    var hasToggled by remember { mutableStateOf(false) }

    LaunchedEffect(expanded) {
        if (!hasToggled) {
            hasToggled = true
            return@LaunchedEffect
        }
        if (expanded) {
            dip.snapTo(0f)
            return@LaunchedEffect
        }
        val quarter = TextFieldAnimationDuration / 4
        dip.animateTo(
            targetValue = 0f,
            animationSpec = keyframes {
                this.durationMillis = TextFieldAnimationDuration
                (-CollapseDipFraction) at quarter using FastOutSlowInEasing
                0f at (quarter * 2) using EaseInOut
                CollapseReboundFraction at (quarter * 3) using EaseInOut
                0f at TextFieldAnimationDuration
            },
        )
    }

    return 1f + dip.value
}
private const val AddIconPlusDegrees = 0f
private const val AddIconCrossDegrees = 45f
private const val AddIconWindUpDegrees = -20f
private const val AddIconWindUpScale = 0.78f
private const val AddIconWindUpMillis = 110
private const val AddIconUnwindWindUpDegrees = 20f
private const val AddIconUnwindWindUpScale = 0.82f
private const val AddIconUnwindWindUpMillis = 110
private const val AddIconSpoolLeadMillis = 50L
private data class AddIconSpool(val rotationDegrees: Float, val scale: Float)

@Composable
private fun rememberAddIconSpool(
    isSearchActive: Boolean,
    isSelectionActive: Boolean,
    isAddModeActive: Boolean,
    hasAddModeContent: Boolean,
    isFabEnabled: Boolean,
    delayMillis: Long = 0L,
    pressed: Boolean = false,
): AddIconSpool {
    val isCross = isSearchActive || isSelectionActive || (isAddModeActive && hasAddModeContent)

    val rotation = remember {
        Animatable(if (isCross) AddIconCrossDegrees else AddIconPlusDegrees)
    }
    val scale = remember { Animatable(1f) }
    var wasCross by remember { mutableStateOf<Boolean?>(null) }
    var wasPressed by remember { mutableStateOf(pressed) }
    var wasSearchActive by remember { mutableStateOf(isSearchActive) }
    var wasAddModeActive by remember { mutableStateOf(isAddModeActive) }

    LaunchedEffect(pressed, isSearchActive, isSelectionActive, isAddModeActive, isCross) {
        val previousCross = wasCross
        val releasedFromPress = wasPressed && !pressed
        val spoolUp = when {
            isSearchActive || wasSearchActive -> isFabEnabled
            isAddModeActive || wasAddModeActive -> hasAddModeContent
            else -> true
        }
        wasCross = isCross
        wasPressed = pressed
        wasSearchActive = isSearchActive
        wasAddModeActive = isAddModeActive
        
        if (previousCross == null) return@LaunchedEffect

        val restDegrees = if (isCross) AddIconCrossDegrees else AddIconPlusDegrees
        if (!spoolUp) {
            if (isCross) rotation.snapTo(restDegrees)
            scale.animateTo(
                targetValue = if (pressed) AddIconWindUpScale else 1f,
                animationSpec = tween(durationMillis = AddIconWindUpMillis, easing = EaseOutCubic),
            )
            return@LaunchedEffect
        }

        val enteredCross = isCross && !previousCross
        val rotateNow = isCross || previousCross
        val pressTurns = rotateNow || (hasAddModeContent && !isSearchActive && !isSelectionActive)

        when {
            pressed -> {
                spoolTo(
                    rotation = rotation,
                    scale = scale,
                    targetDegrees = rotation.value + if (isCross) {
                        AddIconUnwindWindUpDegrees
                    } else {
                        AddIconWindUpDegrees
                    },
                    targetScale = if (isCross) AddIconUnwindWindUpScale else AddIconWindUpScale,
                    spec = tween(
                        durationMillis = if (isCross) AddIconUnwindWindUpMillis else AddIconWindUpMillis,
                        easing = EaseOutCubic,
                    ),
                    isRotatable = pressTurns,
                )
            }
            enteredCross -> {
                val windUpMillis = when {
                    releasedFromPress -> 0L
                    delayMillis > 0L -> (delayMillis - AddIconSpoolLeadMillis).coerceAtLeast(0L)
                    else -> AddIconWindUpMillis.toLong()
                }
                if (windUpMillis > 0L) {
                    spoolTo(
                        rotation = rotation,
                        scale = scale,
                        targetDegrees = AddIconPlusDegrees + AddIconWindUpDegrees,
                        targetScale = AddIconWindUpScale,
                        spec = tween(durationMillis = windUpMillis.toInt(), easing = EaseOutCubic),
                    )
                    delay(windUpMillis.milliseconds)
                }
                spoolTo(
                    rotation = rotation,
                    scale = scale,
                    targetDegrees = AddIconCrossDegrees,
                    targetScale = 1f,
                    spec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
                )
            }
            else -> {
                spoolTo(
                    rotation = rotation,
                    scale = scale,
                    targetDegrees = restDegrees,
                    targetScale = 1f,
                    spec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
                )
            }
        }
    }

    return AddIconSpool(rotationDegrees = rotation.value, scale = scale.value)
}

private fun CoroutineScope.spoolTo(
    rotation: Animatable<Float, AnimationVector1D>,
    scale: Animatable<Float, AnimationVector1D>,
    targetDegrees: Float,
    targetScale: Float,
    spec: FiniteAnimationSpec<Float>,
    isRotatable: Boolean = true,
) {
    if (isRotatable) {
        launch { rotation.animateTo(targetDegrees, spec) }
    }
    launch { scale.animateTo(targetScale, spec) }
}

@Composable
fun SpannedModeFAB(
    modifier: Modifier = Modifier,
    hazeState: HazeState,
    onClick: () -> Unit,
    isSheetOpen: Boolean = false,
    hazeEnabled: Boolean = true,
    hazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin(colorScheme.primary) },
    border: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
) {
    Box(
        modifier = modifier.size(ToolBarHeight),
        contentAlignment = Alignment.Center
    ) {
        val density = LocalDensity.current
        val fabShape = FloatingActionButtonDefaults.shape
        val interactionSource = remember { MutableInteractionSource() }
        val isPressed by interactionSource.collectIsPressedAsState()
        val isHovered by interactionSource.collectIsHoveredAsState()

        val fabIconTint = if (isSheetOpen) {
            colorScheme.onPrimary
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            colorScheme.onPrimaryContainer
        } else {
            colorScheme.onPrimary
        }

        val smallElevationPx = with(density) { SmallerElevation.toPx() }
        val baseShadowAlpha = 0.7f
        val interactiveShadowAlpha = 0.9f

        val currentShadowRadius =
            if (isPressed || isHovered) smallElevationPx * 1.5f else smallElevationPx
        val currentShadowAlpha =
            if (isPressed || isHovered) interactiveShadowAlpha else baseShadowAlpha
        val currentShadowColor = colorScheme.scrim.copy(alpha = currentShadowAlpha)
        val currentYOffsetPx = with(density) { SmallestSpacing.toPx() }

        val fabSize = FloatingActionButtonDefaults.LargeIconSize + ExtraLargerSpacing
        val extraSize = if (isPressed || isHovered) MediumSpacing else SmallMediumSpacing
        val canvasSize = fabSize + extraSize

        Canvas(modifier = Modifier.size(canvasSize)) {
            val fabOutline = fabShape.createOutline(
                size = Size(fabSize.toPx(), fabSize.toPx()),
                layoutDirection = layoutDirection,
                density = density
            )

            val offsetX = (size.width - fabSize.toPx()) / 2f
            val offsetY = (size.height - fabSize.toPx()) / 2f

            val centeredPath = Path().apply {
                addOutline(fabOutline)
                translate(Offset(offsetX, offsetY))
            }

            drawIntoCanvas { canvas ->
                val paint = android.graphics.Paint().apply {
                    isAntiAlias = true
                    style = android.graphics.Paint.Style.STROKE
                    strokeWidth = with(density) { 0.5.dp.toPx() }
                    color = Color.Transparent.toArgb()
                    setShadowLayer(
                        currentShadowRadius,
                        0f,
                        currentYOffsetPx,
                        currentShadowColor.toArgb()
                    )
                }
                canvas.nativeCanvas.drawPath(centeredPath.asAndroidPath(), paint)
            }
        }

        FloatingActionButton(
            onClick = onClick,
            containerColor = if (isSheetOpen) colorScheme.primary else Color.Transparent,
            contentColor = fabIconTint,
            shape = fabShape,
            elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp),
            interactionSource = interactionSource,
            modifier = Modifier
                .size(fabSize)
                .clip(fabShape)
                .then(if (!isSheetOpen) Modifier.background(colorScheme.primary) else Modifier)
                .then(
                    if (hazeEnabled) {
                        Modifier.hazeBlur(
                            input = HazeInput.Sources(hazeState),
                            style = hazeMaterial(),
                        )
                    } else Modifier
                )
                .xenonBorder(border = border, shape = fabShape)
        ) {
            Icon(
                imageVector = Icons.Rounded.SwapHoriz,
                contentDescription = null,
                tint = fabIconTint
            )
        }
    }
}

enum class ToolbarSlot { Both, RailOnly, SearchBarOnly}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun FloatingToolbarContent(
    hazeState: HazeState,
    onSearchQueryChanged: (String) -> Unit,
    currentSearchQuery: String,
    lazyListState: LazyListState,
    allowToolbarScrollBehavior: Boolean,
    selectedNoteIds: List<Int>,
    onClearSelection: () -> Unit,
    isAddModeActive: Boolean,
    onAddModeToggle: () -> Unit,
    isSearchActive: Boolean,
    onIsSearchActiveChange: (Boolean) -> Unit,
    isSearchEnabled: Boolean = true,
    isFabEnabled: Boolean = true,
    fabOverride: @Composable (() -> Unit)? = null,
    selectionContentOverride: @Composable (RowScope.() -> Unit)? = null,
    addModeContentOverride: @Composable (RowScope.() -> Unit)? = null,
    defaultContent: @Composable ((iconsAlphaDuration: Int, showActionIconsExceptSearch: Boolean) -> Unit)? = null,
    contentOverride: @Composable (RowScope.() -> Unit)? = null,
    defaultColor: Color = colorScheme.surfaceDim,
    isSelectedColor: Color = colorScheme.secondaryContainer,
    isAddModeColor: Color = colorScheme.secondaryContainer,
    contentStartInset: Dp = NoPadding,
    useVerticalToolbar: Boolean = false,
    railWidth: Dp = 80.dp,
    slot: ToolbarSlot = ToolbarSlot.Both,
    railOnly: Boolean = false,
    contentTopInset: Dp = NoPadding,
    // Spanned mode parameters
    isSpannedMode: Boolean = false,
    fabOnLeftInSpannedMode: Boolean = true,
    spannedModeHingeGap: Dp = NoSpacer,
    spannedModeFab: @Composable ((onClick: () -> Unit) -> Unit)? = null,
    // Haze + border parameters
    hazeEnabled: Boolean = true,
    hazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin() },
    border: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
    fabHazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin(colorScheme.primary) },
    fabBorder: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
) {
    if (railOnly) return

    val railAllowedOnDevice = !com.xenon.mylibrary.theme.LocalDeviceConfig.current.isSurfaceDuo

    val useRail = useVerticalToolbar && railAllowedOnDevice
    val drawRail = useRail && slot != ToolbarSlot.SearchBarOnly
    val drawBottomSearch =
        !useRail || slot != ToolbarSlot.RailOnly
    var sawSheet by rememberSaveable { mutableStateOf(false) }
    if (contentOverride != null) sawSheet = true

    var cachedContentOverride by remember {
        mutableStateOf<(@Composable RowScope.() -> Unit)?>(null)
    }
    if (contentOverride != null) cachedContentOverride = contentOverride

    var cachedFabOverride by remember {
        mutableStateOf<(@Composable () -> Unit)?>(null)
    }
    if (fabOverride != null) cachedFabOverride = fabOverride

    LaunchedEffect(contentOverride) {
        if (contentOverride == null && sawSheet) {
            delay(600L.milliseconds)
            sawSheet = false
            cachedContentOverride = null
            cachedFabOverride = null
        }
    }
    val useRailForBottomSlot = useRail && !sawSheet

    val effectiveContentOverride =
        if (useRail && sawSheet) cachedContentOverride else contentOverride

    val effectiveFabOverride =
        if (useRail && sawSheet) cachedFabOverride else fabOverride

    val horizontalOwnsContent = !useRail && contentOverride != null
    val hasAddModeContent = addModeContentOverride != null

    val contentSpansBothPanels =
        com.xenon.mylibrary.LocalContentSpansBothPanels.current
    val useSpannedSplit = isSpannedMode && contentSpansBothPanels

    if (useSpannedSplit) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = contentStartInset),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.weight(1f).wrapContentWidth(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center,
            ) {
                if (fabOnLeftInSpannedMode) {
                    SingleToolbarInstance(
                        hazeState = hazeState,
                        onSearchQueryChanged = onSearchQueryChanged,
                        currentSearchQuery = currentSearchQuery,
                        lazyListState = lazyListState,
                        allowToolbarScrollBehavior = allowToolbarScrollBehavior,
                        selectedNoteIds = selectedNoteIds,
                        onClearSelection = onClearSelection,
                        isAddModeActive = isAddModeActive,
                        onAddModeToggle = onAddModeToggle,
                        isSearchActive = isSearchActive,
                        onIsSearchActiveChange = onIsSearchActiveChange,
                        isSearchEnabled = isSearchEnabled,
                        isFabEnabled = isFabEnabled,
                        fabOverride = fabOverride,
                        selectionContentOverride = selectionContentOverride,
                        addModeContentOverride = addModeContentOverride,
                        defaultContent = defaultContent,
                        contentOverride = contentOverride,
                        defaultColor = defaultColor,
                        isSelectedColor = isSelectedColor,
                        isAddModeColor = isAddModeColor,
                        contentStartInset = NoPadding,
                        hazeEnabled = hazeEnabled,
                        fabHazeMaterial = fabHazeMaterial,
                        fabBorder = fabBorder,
                    )
                } else {
                    spannedModeFab?.invoke { }
                        ?: SpannedModeFAB(
                            hazeState = hazeState,
                            onClick = { },
                            hazeEnabled = hazeEnabled,
                            hazeMaterial = fabHazeMaterial,
                            border = fabBorder,
                        )
                }
            }

            Spacer(modifier = Modifier.width(spannedModeHingeGap))

            Box(
                modifier = Modifier.weight(1f).wrapContentWidth(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center,
            ) {
                if (!fabOnLeftInSpannedMode) {
                    SingleToolbarInstance(
                        hazeState = hazeState,
                        onSearchQueryChanged = onSearchQueryChanged,
                        currentSearchQuery = currentSearchQuery,
                        lazyListState = lazyListState,
                        allowToolbarScrollBehavior = allowToolbarScrollBehavior,
                        selectedNoteIds = selectedNoteIds,
                        onClearSelection = onClearSelection,
                        isAddModeActive = isAddModeActive,
                        onAddModeToggle = onAddModeToggle,
                        isSearchActive = isSearchActive,
                        onIsSearchActiveChange = onIsSearchActiveChange,
                        isSearchEnabled = isSearchEnabled,
                        isFabEnabled = isFabEnabled,
                        fabOverride = fabOverride,
                        selectionContentOverride = selectionContentOverride,
                        addModeContentOverride = addModeContentOverride,
                        defaultContent = defaultContent,
                        contentOverride = contentOverride,
                        defaultColor = defaultColor,
                        isSelectedColor = isSelectedColor,
                        isAddModeColor = isAddModeColor,
                        contentStartInset = NoPadding,
                        hazeEnabled = hazeEnabled,
                        fabHazeMaterial = fabHazeMaterial,
                        fabBorder = fabBorder,
                    )
                } else {
                    spannedModeFab?.invoke { }
                        ?: SpannedModeFAB(
                            hazeState = hazeState,
                            onClick = { },
                            hazeEnabled = hazeEnabled,
                            hazeMaterial = fabHazeMaterial,
                            border = fabBorder,
                        )
                }
            }
        }
    } else if (drawRail) {
        val railAddModeContent: (@Composable ColumnScope.() -> Unit)? =
            addModeContentOverride?.let { content ->
                { Row { content() } }
            }

        VerticalSingleToolbarInstance(
            hazeState = hazeState,
            onSearchQueryChanged = onSearchQueryChanged,
            currentSearchQuery = currentSearchQuery,
            lazyListState = lazyListState,
            allowToolbarScrollBehavior = allowToolbarScrollBehavior,
            selectedNoteIds = selectedNoteIds,
            onClearSelection = onClearSelection,
            isAddModeActive = isAddModeActive,
            onAddModeToggle = onAddModeToggle,
            isSearchActive = isSearchActive,
            onIsSearchActiveChange = onIsSearchActiveChange,
            isSearchEnabled = isSearchEnabled,
            isFabEnabled = isFabEnabled,
            fabOverride = null,
            selectionContentOverride = null,
            addModeContentOverride = railAddModeContent,
            defaultContent = defaultContent,
            contentOverride = null,
            isSheetActive = horizontalOwnsContent,
            defaultColor = defaultColor,
            isSelectedColor = isSelectedColor,
            isAddModeColor = isAddModeColor,
            docked = true,
            dockedWidth = railWidth,
            showSearchBarInBottomBar = drawBottomSearch,
            railOwnsFab = true,
            contentTopInset = contentTopInset,
            hasAddModeContent = railAddModeContent != null,
            hazeEnabled = hazeEnabled,
            hazeMaterial = hazeMaterial,
            border = border,
            fabHazeMaterial = fabHazeMaterial,
            fabBorder = fabBorder,
        )
    } else if (useRailForBottomSlot) {
        VerticalSingleToolbarInstance(
            hazeState = hazeState,
            onSearchQueryChanged = onSearchQueryChanged,
            currentSearchQuery = currentSearchQuery,
            lazyListState = lazyListState,
            allowToolbarScrollBehavior = allowToolbarScrollBehavior,
            selectedNoteIds = selectedNoteIds,
            onClearSelection = onClearSelection,
            isAddModeActive = isAddModeActive,
            onAddModeToggle = onAddModeToggle,
            isSearchActive = isSearchActive,
            onIsSearchActiveChange = onIsSearchActiveChange,
            isSearchEnabled = isSearchEnabled,
            isFabEnabled = isFabEnabled,
            fabOverride = fabOverride,
            selectionContentOverride = null,
            addModeContentOverride = null,
            defaultContent = defaultContent,
            contentOverride = null,
            defaultColor = defaultColor,
            isSelectedColor = isSelectedColor,
            isAddModeColor = isAddModeColor,
            docked = true,
            dockedWidth = railWidth,
            showSearchBarInBottomBar = true,
            railOwnsFab = true,
            showRail = false,
            isSheetActive = horizontalOwnsContent,
            hasAddModeContent = hasAddModeContent,
            hazeEnabled = hazeEnabled,
            hazeMaterial = hazeMaterial,
            border = border,
            fabHazeMaterial = fabHazeMaterial,
            fabBorder = fabBorder,
        )
    } else {
        SingleToolbarInstance(
            hazeState = hazeState,
            onSearchQueryChanged = onSearchQueryChanged,
            currentSearchQuery = currentSearchQuery,
            lazyListState = lazyListState,
            allowToolbarScrollBehavior = allowToolbarScrollBehavior,
            selectedNoteIds = selectedNoteIds,
            onClearSelection = onClearSelection,
            isAddModeActive = isAddModeActive,
            onAddModeToggle = onAddModeToggle,
            isSearchActive = isSearchActive,
            onIsSearchActiveChange = onIsSearchActiveChange,
            isSearchEnabled = isSearchEnabled,
            isFabEnabled = isFabEnabled,
            fabOverride = effectiveFabOverride,
            selectionContentOverride = selectionContentOverride,
            addModeContentOverride = addModeContentOverride,
            defaultContent = defaultContent,
            contentOverride = effectiveContentOverride,
            defaultColor = defaultColor,
            isSelectedColor = isSelectedColor,
            isAddModeColor = isAddModeColor,
            contentStartInset = contentStartInset,
            anchoredToRailHost = useRail,
            sheetOpen = contentOverride != null,
            hasAddModeContent = hasAddModeContent,
            hazeEnabled = hazeEnabled,
            fabHazeMaterial = fabHazeMaterial,
            fabBorder = fabBorder,
        )
    }
}

@SuppressLint("ConfigurationScreenWidthHeight", "UseOfNonLambdaOffsetOverload")
@OptIn(FlowPreview::class)
@Composable
private fun SingleToolbarInstance(
    hazeState: HazeState,
    onSearchQueryChanged: (String) -> Unit,
    currentSearchQuery: String,
    lazyListState: LazyListState,
    allowToolbarScrollBehavior: Boolean,
    selectedNoteIds: List<Int>,
    onClearSelection: () -> Unit,
    isAddModeActive: Boolean,
    onAddModeToggle: () -> Unit,
    isSearchActive: Boolean,
    onIsSearchActiveChange: (Boolean) -> Unit,
    isSearchEnabled: Boolean,
    isFabEnabled: Boolean,
    fabOverride: @Composable (() -> Unit)?,
    selectionContentOverride: @Composable (RowScope.() -> Unit)?,
    addModeContentOverride: @Composable (RowScope.() -> Unit)?,
    defaultContent: @Composable ((iconsAlphaDuration: Int, showActionIconsExceptSearch: Boolean) -> Unit)?,
    contentOverride: @Composable (RowScope.() -> Unit)?,
    defaultColor: Color,
    isSelectedColor: Color,
    isAddModeColor: Color,
    contentStartInset: Dp,
    anchoredToRailHost: Boolean = false,
    sheetOpen: Boolean = false,
    hasAddModeContent: Boolean = true,
    hazeEnabled: Boolean = true,
    fabHazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin(colorScheme.primary) },
    fabBorder: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
) {
    val isSelectionActive = selectedNoteIds.isNotEmpty()
    val isSheetModeActive = contentOverride != null

    var showActionIconsExceptSearch by rememberSaveable { mutableStateOf(true) }
    var canShowTextField by rememberSaveable { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    val iconsAlphaDuration = 500
    val iconsClearanceTime = iconsAlphaDuration + 200
    val textFieldExistenceDelay = iconsAlphaDuration - 100

    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp.dp
    val density = LocalDensity.current

    val startPadding = LargestPadding
    val endPadding = LargestPadding
    val internalStartPadding = MediumPadding
    val internalEndPadding = MediumPadding
    val iconSize = IconSizeExtraLarge
    val spaceBetweenToolbarAndFab = MediumSpacer
    val fabSize = DefaultFABSize
    val totalSubtractionInDp =
        startPadding + internalStartPadding + iconSize + internalEndPadding + spaceBetweenToolbarAndFab + fabSize + endPadding

    val maxTextFieldWidth = (screenWidthDp - totalSubtractionInDp).coerceIn(0.dp, 280.dp)
    var toolbarVisibleState by rememberSaveable { mutableStateOf(!anchoredToRailHost) }

    if (anchoredToRailHost) {
        LaunchedEffect(sheetOpen) {
            toolbarVisibleState = sheetOpen
        }
    }

    LaunchedEffect(isSelectionActive) {
        if (isSelectionActive && isSearchActive) {
            onIsSearchActiveChange(false)
            onSearchQueryChanged("")
            keyboardController?.hide()
        }
    }
    LaunchedEffect(
        lazyListState,
        isSearchActive,
        allowToolbarScrollBehavior,
        isSelectionActive,
        isAddModeActive,
        anchoredToRailHost
    ) {
        if (anchoredToRailHost) return@LaunchedEffect
        if (isSearchActive || !allowToolbarScrollBehavior || isSelectionActive || isAddModeActive) {
            toolbarVisibleState = true
        } else {
            var previousOffset = lazyListState.firstVisibleItemScrollOffset
            var previousIndex = lazyListState.firstVisibleItemIndex

            snapshotFlow {
                ScrollState(
                    firstVisibleItemIndex = lazyListState.firstVisibleItemIndex,
                    firstVisibleItemScrollOffset = lazyListState.firstVisibleItemScrollOffset,
                    isScrollInProgress = lazyListState.isScrollInProgress,
                    canScrollForward = lazyListState.canScrollForward
                )
            }.distinctUntilChanged().map { currentState ->
                val isAtBottom = !currentState.canScrollForward
                val scrollingUp = currentState.firstVisibleItemIndex < previousIndex || currentState.firstVisibleItemIndex <= previousIndex && currentState.firstVisibleItemScrollOffset < previousOffset
                previousOffset = currentState.firstVisibleItemScrollOffset
                previousIndex = currentState.firstVisibleItemIndex

                Triple(scrollingUp, currentState.isScrollInProgress, isAtBottom)
            }.collect { [scrollingUp, isScrolling, isAtBottom] ->
                if (isScrolling) {
                    toolbarVisibleState = scrollingUp
                }
                if (isAtBottom) {
                    toolbarVisibleState = true
                }
            }
        }
    }

    LaunchedEffect(lazyListState, allowToolbarScrollBehavior, isSearchActive, anchoredToRailHost) {
        if (anchoredToRailHost) return@LaunchedEffect
        if (!isSearchActive && allowToolbarScrollBehavior) {
            snapshotFlow { lazyListState.isScrollInProgress }.debounce(2000L.milliseconds)
                .collect { isScrolling ->
                    if (!isScrolling) {
                        toolbarVisibleState = true
                    }
                }
        }
    }

    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            delay(iconsClearanceTime.toLong().milliseconds)
            showActionIconsExceptSearch = false
        } else {
            showActionIconsExceptSearch = true
        }
    }

    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            delay(textFieldExistenceDelay.toLong().milliseconds)
            canShowTextField = true
            focusRequester.requestFocus()
        } else {
            canShowTextField = false
        }
    }

    val bottomPaddingNavigationBar =
        WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val imePaddingValues = WindowInsets.ime.asPaddingValues()
    val imeHeight = imePaddingValues.calculateBottomPadding()

    val targetBottomPadding = remember(imeHeight, bottomPaddingNavigationBar, imePaddingValues) {
        val calculatedPadding = if (imeHeight > bottomPaddingNavigationBar) {
            imeHeight + MediumLargePadding
        } else {
            max(bottomPaddingNavigationBar, imePaddingValues.calculateTopPadding()) + MediumLargePadding
        }
        max(calculatedPadding, NoPadding)
    }

    val animatedBottomPadding by animateDpAsState(
        targetValue = targetBottomPadding,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
        label = "bottomPaddingAnimation"
    )

    val toolbarHeight = ToolBarHeight
    val toolbarOffsetTarget = if (toolbarVisibleState) NoSpacer else toolbarHeight + MediumLargePadding + ExtraBiggestSpacer

    val animatedToolbarOffset by animateDpAsState(
        targetValue = toolbarOffsetTarget,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "toolbarOffsetAnimation"
    )

    val bottomBarClearance = LocalBottomBarClearance.current
    val clearance = rememberBarReserve()
    SideEffect {
        bottomBarClearance.set(clearance)
    }

    val textFieldFraction by animateFloatAsState(
        targetValue = if (canShowTextField) 1F else 0F,
        animationSpec = tween(durationMillis = TextFieldAnimationDuration),
        label = "textFieldFraction"
    )

    val textFieldWidthFraction by animateFloatAsState(
        targetValue = if (canShowTextField) 1F else 0F,
        animationSpec = toolbarWidthSpec(expanded = canShowTextField),
        label = "textFieldWidthFraction"
    )

    val collapseBounce = rememberCollapseBounce(canShowTextField)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = animatedBottomPadding.coerceAtLeast(NoPadding))
            .offset(y = animatedToolbarOffset)
            .padding(start = contentStartInset),
        contentAlignment = Alignment.Center
    ) {
        val animatedToolbarColor by animateColorAsState(
            targetValue = when {
                isSheetModeActive -> defaultColor
                isSelectionActive -> isSelectedColor
                isAddModeActive -> isAddModeColor
                else -> defaultColor
            },
            animationSpec = tween(durationMillis = 500),
            label = "toolbarColor"
        )

        val floatingBtnWidth by remember {
            derivedStateOf {
                if (!isFabEnabled) {
                    ToolBarHeight * (1 - textFieldWidthFraction).coerceAtLeast(0f)
                } else {
                    NoSpacing
                }
            }
        }

        HorizontalFloatingToolbar(
            expanded = true,
            floatingActionButton = {
                if (fabOverride != null) {
                    fabOverride()
                } else {
                    AnimatedVisibility(
                        visible = isSearchActive || isFabEnabled,
                        enter = slideInHorizontally { fullWidth -> -fullWidth / 2 } + fadeIn(animationSpec = tween(delayMillis = 600)),
                        exit = slideOutHorizontally { fullWidth -> -fullWidth / 2 } + fadeOut()
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            val fabShape = FloatingActionButtonDefaults.shape
                            val interactionSource = remember { MutableInteractionSource() }
                            val isPressed by interactionSource.collectIsPressedAsState()
                            val isHovered by interactionSource.collectIsHoveredAsState()

                            val fabIconTint = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                                colorScheme.onPrimaryContainer
                            } else {
                                colorScheme.onPrimary
                            }
                            val smallElevationPx = with(density) { SmallerElevation.toPx() }
                            val baseShadowAlpha = 0.7f
                            val interactiveShadowAlpha = 0.9f
                            val currentShadowRadius = if (isPressed || isHovered) smallElevationPx * 1.5f else smallElevationPx
                            val currentShadowAlpha = if (isPressed || isHovered) interactiveShadowAlpha else baseShadowAlpha
                            val currentShadowColor = colorScheme.scrim.copy(alpha = currentShadowAlpha)
                            val currentYOffsetPx = with(density) { SmallestSpacing.toPx() }

                            Canvas(
                                modifier = Modifier.size(
                                    FloatingActionButtonDefaults.LargeIconSize + ExtraLargerSpacing + if (isPressed || isHovered) MediumSpacing else SmallMediumSpacing
                                )
                            ) {
                                val outline = fabShape.createOutline(this.size, layoutDirection, density)
                                val composePath = Path().apply { addOutline(outline) }
                                drawIntoCanvas { canvas ->
                                    val frameworkPaint = android.graphics.Paint().apply {
                                        isAntiAlias = true
                                        style = android.graphics.Paint.Style.STROKE
                                        strokeWidth = with(this@Canvas) { 0.5.dp.toPx() }
                                        color = Color.Transparent.toArgb()
                                        setShadowLayer(
                                            currentShadowRadius,
                                            0f,
                                            currentYOffsetPx,
                                            currentShadowColor.toArgb()
                                        )
                                    }
                                    canvas.nativeCanvas.drawPath(composePath.asAndroidPath(), frameworkPaint)
                                }
                            }

                            val spool = rememberAddIconSpool(
                                isSearchActive = isSearchActive,
                                isSelectionActive = isSelectionActive,
                                isAddModeActive = isAddModeActive,
                                hasAddModeContent = hasAddModeContent,
                                isFabEnabled = isFabEnabled,
                                delayMillis = if (isSearchActive) 700L else 0L,
                                pressed = isPressed,
                            )

                            FloatingActionButton(
                                onClick = {
                                    when {
                                        isSelectionActive -> onClearSelection()
                                        isSearchActive -> {
                                            onSearchQueryChanged("")
                                            keyboardController?.hide()
                                            onIsSearchActiveChange(false)
                                        }
                                        else -> onAddModeToggle()
                                    }
                                },
                                containerColor = Color.Transparent,
                                shape = fabShape,
                                elevation = FloatingActionButtonDefaults.elevation(NoElevation, NoElevation, NoElevation, NoElevation),
                                interactionSource = interactionSource,
                                modifier = Modifier
                                    .clip(FloatingActionButtonDefaults.shape)
                                    .background(colorScheme.primary)
                                    .then(
                                        if (hazeEnabled) {
                                            Modifier.hazeBlur(
                                                input = HazeInput.Sources(hazeState),
                                                style = fabHazeMaterial(),
                                            )
                                        } else Modifier
                                    )
                                    .xenonBorder(border = fabBorder, shape = fabShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = if (isSearchActive || isSelectionActive) stringResource(R.string.cancel) else stringResource(R.string.add),
                                    tint = fabIconTint,
                                    modifier = Modifier
                                        .rotate(spool.rotationDegrees)
                                        .scale(spool.scale)
                                )
                            }
                        }
                    }
                }
            },
            colors = FloatingToolbarDefaults.standardFloatingToolbarColors(animatedToolbarColor),
            contentPadding = FloatingToolbarDefaults.ContentPadding,
            modifier = Modifier
                .graphicsLayer { scaleX = collapseBounce }
                .height(toolbarHeight)
                .padding(start = floatingBtnWidth)
        ) {
            Crossfade(
                targetState = Triple(isSelectionActive, isAddModeActive, isSheetModeActive),
                label = "toolbar-content-crossfade"
            ) { [selectionActive, addModeActive, sheetModeActive] ->
                when {
                    sheetModeActive -> {
                        contentOverride?.invoke(this)
                    }
                    selectionActive -> {
                        selectionContentOverride?.invoke(this)
                    }
                    addModeActive -> {
                        addModeContentOverride?.invoke(this)
                    }
                    else -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (isSearchEnabled) {
                                IconButton(onClick = { onIsSearchActiveChange(true) }) {
                                    Icon(
                                        Icons.Filled.Search,
                                        contentDescription = stringResource(R.string.search),
                                        tint = colorScheme.onSurface
                                    )
                                }
                            }
                            Box(contentAlignment = Alignment.Center) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    AnimatedVisibility(
                                        visible = showActionIconsExceptSearch && !isSearchActive,
                                        enter = fadeIn(animationSpec = tween(durationMillis = 450)),
                                        exit = shrinkHorizontally(animationSpec = tween(durationMillis = 100, delayMillis = iconsClearanceTime)) +
                                                fadeOut(animationSpec = tween(durationMillis = 100, delayMillis = iconsClearanceTime))
                                    ) {
                                        defaultContent?.invoke(iconsAlphaDuration, showActionIconsExceptSearch)
                                    }
                                }

                                XenonTextField(
                                    value = currentSearchQuery,
                                    enabled = canShowTextField,
                                    onValueChange = onSearchQueryChanged,
                                    modifier = Modifier
                                        .width(maxTextFieldWidth * textFieldWidthFraction.coerceAtLeast(0f))
                                        .alpha(textFieldFraction * textFieldFraction)
                                        .focusRequester(focusRequester),
                                    placeholder = { Text(stringResource(R.string.search)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                    keyboardActions = KeyboardActions(onSearch = { keyboardController?.hide() })
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun VerticalFloatingToolbarContent(
    hazeState: HazeState,
    onSearchQueryChanged: (String) -> Unit,
    currentSearchQuery: String,
    lazyListState: LazyListState,
    allowToolbarScrollBehavior: Boolean,
    selectedNoteIds: List<Int>,
    onClearSelection: () -> Unit,
    isAddModeActive: Boolean,
    onAddModeToggle: () -> Unit,
    isSearchActive: Boolean,
    onIsSearchActiveChange: (Boolean) -> Unit,
    isSearchEnabled: Boolean = true,
    isFabEnabled: Boolean = true,
    fabOverride: @Composable (() -> Unit)? = null,
    selectionContentOverride: @Composable (ColumnScope.() -> Unit)? = null,
    addModeContentOverride: @Composable (ColumnScope.() -> Unit)? = null,
    defaultContent: @Composable ((iconsAlphaDuration: Int, showActionIconsExceptSearch: Boolean) -> Unit)? = null,
    contentOverride: @Composable (ColumnScope.() -> Unit)? = null,
    defaultColor: Color = colorScheme.surfaceDim,
    isSelectedColor: Color = colorScheme.secondaryContainer,
    isAddModeColor: Color = colorScheme.secondaryContainer,
    docked: Boolean = false,
    dockedWidth: Dp = 80.dp,
    hazeEnabled: Boolean = true,
    hazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin() },
    border: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
    fabHazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin(colorScheme.primary) },
    fabBorder: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
) {
    val hasAddModeContent = addModeContentOverride != null

    VerticalSingleToolbarInstance(
        hazeState = hazeState,
        onSearchQueryChanged = onSearchQueryChanged,
        currentSearchQuery = currentSearchQuery,
        lazyListState = lazyListState,
        allowToolbarScrollBehavior = allowToolbarScrollBehavior,
        selectedNoteIds = selectedNoteIds,
        onClearSelection = onClearSelection,
        isAddModeActive = isAddModeActive,
        onAddModeToggle = onAddModeToggle,
        isSearchActive = isSearchActive,
        onIsSearchActiveChange = onIsSearchActiveChange,
        isSearchEnabled = isSearchEnabled,
        isFabEnabled = isFabEnabled,
        fabOverride = fabOverride,
        selectionContentOverride = selectionContentOverride,
        addModeContentOverride = addModeContentOverride,
        defaultContent = defaultContent,
        contentOverride = contentOverride,
        defaultColor = defaultColor,
        isSelectedColor = isSelectedColor,
        isAddModeColor = isAddModeColor,
        docked = docked,
        dockedWidth = dockedWidth,
        showSearchBarInBottomBar = true,
        railOwnsFab = false,
        hasAddModeContent = hasAddModeContent,
        hazeEnabled = hazeEnabled,
        hazeMaterial = hazeMaterial,
        border = border,
        fabHazeMaterial = fabHazeMaterial,
        fabBorder = fabBorder,
    )
}

@Composable
private fun rememberBarReserve(): Dp {
    val imeBottom = WindowInsets.ime.asPaddingValues().calculateBottomPadding()
    val safeDrawingBottom =
        WindowInsets.safeDrawing.asPaddingValues().calculateBottomPadding()
    return max(imeBottom, safeDrawingBottom) + ToolBarHeight + MediumPadding + LargestPadding
}


@Composable
private fun rememberBarClearance(progress: Float): Dp {
    val safeDrawingBottom =
        WindowInsets.safeDrawing.asPaddingValues().calculateBottomPadding()
    val idle = safeDrawingBottom + LargestPadding
    return lerp(idle, rememberBarReserve(), progress.coerceIn(0f, 1f))
}

@SuppressLint("ConfigurationScreenWidthHeight", "UseOfNonLambdaOffsetOverload")
@OptIn(FlowPreview::class)
@Composable
private fun VerticalSingleToolbarInstance(
    hazeState: HazeState,
    onSearchQueryChanged: (String) -> Unit,
    currentSearchQuery: String,
    lazyListState: LazyListState,
    allowToolbarScrollBehavior: Boolean,
    selectedNoteIds: List<Int>,
    onClearSelection: () -> Unit,
    isAddModeActive: Boolean,
    onAddModeToggle: () -> Unit,
    isSearchActive: Boolean,
    onIsSearchActiveChange: (Boolean) -> Unit,
    isSearchEnabled: Boolean,
    isFabEnabled: Boolean,
    fabOverride: @Composable (() -> Unit)?,
    selectionContentOverride: @Composable (ColumnScope.() -> Unit)?,
    addModeContentOverride: @Composable (ColumnScope.() -> Unit)?,
    defaultContent: @Composable ((iconsAlphaDuration: Int, showActionIconsExceptSearch: Boolean) -> Unit)?,
    contentOverride: @Composable (ColumnScope.() -> Unit)?,
    defaultColor: Color,
    isSelectedColor: Color,
    isAddModeColor: Color,
    docked: Boolean,
    dockedWidth: Dp,
    showSearchBarInBottomBar: Boolean = true,
    railOwnsFab: Boolean = false,
    showRail: Boolean = true,
    isSheetActive: Boolean = false,
    contentTopInset: Dp = NoPadding,
    hasAddModeContent: Boolean = true,
    hazeEnabled: Boolean = true,
    hazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin() },
    border: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
    fabHazeMaterial: @Composable () -> HazeBlurStyle = { HazeMaterials.ultraThin(colorScheme.primary) },
    fabBorder: XenonBorder = if (hazeEnabled) XenonBorder.Hairline else XenonBorder.Disabled,
) {
    val isSelectionActive = selectedNoteIds.isNotEmpty()
    val isSheetModeActive = contentOverride != null

    var showActionIconsExceptSearch by rememberSaveable { mutableStateOf(true) }
    var canShowTextField by rememberSaveable { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    val iconsAlphaDuration = 500
    val iconsClearanceTime = iconsAlphaDuration + 200

    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp.dp
    val density = LocalDensity.current

    val startPadding = LargestPadding
    val endPadding = LargestPadding
    val internalStartPadding = MediumPadding
    val internalEndPadding = MediumPadding
    val iconSize = IconSizeExtraLarge
    val spaceBetweenToolbarAndFab = MediumSpacer
    val fabSize = DefaultFABSize
    val totalSubtractionInDp =
        startPadding + internalStartPadding + iconSize + internalEndPadding + spaceBetweenToolbarAndFab + fabSize + endPadding

    val maxTextFieldWidth = (screenWidthDp - totalSubtractionInDp).coerceIn(0.dp, 280.dp)
    val railMode = !showRail
    var toolbarVisibleState by rememberSaveable { mutableStateOf(!railMode) }

    LaunchedEffect(railMode, isSearchActive, isSheetActive) {
        if (railMode) {
            toolbarVisibleState = isSearchActive || isSheetActive
        }
    }

    LaunchedEffect(isSelectionActive) {
        if (isSelectionActive && isSearchActive) {
            onIsSearchActiveChange(false)
            onSearchQueryChanged("")
            keyboardController?.hide()
        }
    }

    LaunchedEffect(
        lazyListState,
        isSearchActive,
        allowToolbarScrollBehavior,
        isSelectionActive,
        isAddModeActive,
        railMode
    ) {
        if (railMode) return@LaunchedEffect
        if (isSearchActive || !allowToolbarScrollBehavior || isSelectionActive || isAddModeActive) {
            toolbarVisibleState = true
        } else {
            var previousOffset = lazyListState.firstVisibleItemScrollOffset
            var previousIndex = lazyListState.firstVisibleItemIndex

            snapshotFlow {
                ScrollState(
                    firstVisibleItemIndex = lazyListState.firstVisibleItemIndex,
                    firstVisibleItemScrollOffset = lazyListState.firstVisibleItemScrollOffset,
                    isScrollInProgress = lazyListState.isScrollInProgress,
                    canScrollForward = lazyListState.canScrollForward
                )
            }.distinctUntilChanged().map { currentState ->
                val isAtBottom = !currentState.canScrollForward
                val scrollingUp = currentState.firstVisibleItemIndex < previousIndex || currentState.firstVisibleItemIndex <= previousIndex && currentState.firstVisibleItemScrollOffset < previousOffset
                previousOffset = currentState.firstVisibleItemScrollOffset
                previousIndex = currentState.firstVisibleItemIndex

                Triple(scrollingUp, currentState.isScrollInProgress, isAtBottom)
            }.collect { [scrollingUp, isScrolling, isAtBottom] ->
                if (isScrolling) {
                    toolbarVisibleState = scrollingUp
                }
                if (isAtBottom) {
                    toolbarVisibleState = true
                }
            }
        }
    }

    LaunchedEffect(lazyListState, allowToolbarScrollBehavior, isSearchActive, railMode) {
        if (railMode) return@LaunchedEffect
        if (!isSearchActive && allowToolbarScrollBehavior) {
            snapshotFlow { lazyListState.isScrollInProgress }.debounce(2000L.milliseconds)
                .collect { isScrolling ->
                    if (!isScrolling) {
                        toolbarVisibleState = true
                    }
                }
        }
    }

    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            delay(iconsClearanceTime.toLong().milliseconds)
            showActionIconsExceptSearch = false
        } else {
            showActionIconsExceptSearch = true
        }
    }

    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            canShowTextField = true
            focusRequester.requestFocus()
        } else {
            canShowTextField = false
        }
    }

    val bottomPaddingNavigationBar =
        WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val imePaddingValues = WindowInsets.ime.asPaddingValues()
    val imeHeight = imePaddingValues.calculateBottomPadding()

    val targetBottomPadding = remember(imeHeight, bottomPaddingNavigationBar, imePaddingValues) {
        val calculatedPadding = if (imeHeight > bottomPaddingNavigationBar) {
            imeHeight + MediumLargePadding
        } else {
            max(bottomPaddingNavigationBar, imePaddingValues.calculateTopPadding()) + MediumLargePadding
        }
        max(calculatedPadding, NoPadding)
    }

    val animatedBottomPadding by animateDpAsState(
        targetValue = targetBottomPadding,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
        label = "bottomPaddingAnimation"
    )

    val toolbarHeight = ToolBarHeight
    val toolbarOffsetTarget = if (toolbarVisibleState) NoSpacer else toolbarHeight + MediumLargePadding + ExtraBiggestSpacer

    val animatedToolbarOffset by animateDpAsState(
        targetValue = toolbarOffsetTarget,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "toolbarOffsetAnimation"
    )

    val animatedToolbarVisibility by animateFloatAsState(
        targetValue = if (toolbarVisibleState) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "toolbarVisibilityAnimation"
    )

    val textFieldFraction by animateFloatAsState(
        targetValue = if (canShowTextField) 1F else 0F,
        animationSpec = tween(durationMillis = TextFieldAnimationDuration),
        label = "textFieldFraction"
    )

    val textFieldWidthFraction by animateFloatAsState(
        targetValue = if (canShowTextField) 1F else 0F,
        animationSpec = toolbarWidthSpec(expanded = canShowTextField),
        label = "textFieldWidthFraction"
    )

    val collapseBounce = rememberCollapseBounce(canShowTextField)

    val animatedToolbarColor by animateColorAsState(
        targetValue = when {
            isSheetModeActive -> defaultColor
            isSelectionActive -> isSelectedColor
            isAddModeActive -> isAddModeColor
            else -> defaultColor
        },
        animationSpec = tween(durationMillis = 500),
        label = "toolbarColor"
    )

    val fabDiameter = if (docked) DefaultFABSize else FloatingActionButtonDefaults.LargeIconSize

    val railFabGapFraction by animateFloatAsState(
        targetValue = if (isSearchActive || isFabEnabled) 1f else 0f,
        animationSpec = tween(durationMillis = 300, easing = EaseOutCubic),
        label = "railFabGapFraction",
    )
    val railFabSpacing: Dp = MediumSpacer * railFabGapFraction

    val fabContent: @Composable () -> Unit = {
        if (fabOverride != null) {
            fabOverride()
        } else {
            val noAddAction = !isFabEnabled
            val railSlideSpec = tween<Float>(durationMillis = 300, easing = EaseOutCubic)
            val railSlideSpecSize = tween<IntSize>(durationMillis = 300, easing = EaseOutCubic)
            val railSlideSpecOffset = tween<IntOffset>(durationMillis = 300, easing = EaseOutCubic)

            AnimatedVisibility(
                visible = isSearchActive || isFabEnabled,
                enter = if (noAddAction) {
                    expandVertically(
                        animationSpec = railSlideSpecSize,
                        expandFrom = Alignment.Bottom,
                        clip = false,
                    ) + slideInVertically(
                        animationSpec = railSlideSpecOffset,
                        initialOffsetY = { it },
                    ) + fadeIn(animationSpec = railSlideSpec)
                } else {
                    slideInHorizontally { fullWidth -> -fullWidth / 2 } +
                            fadeIn(animationSpec = tween(durationMillis = 200))
                },
                exit = if (noAddAction) {
                    shrinkVertically(
                        animationSpec = railSlideSpecSize,
                        shrinkTowards = Alignment.Bottom,
                        clip = false,
                    ) + slideOutVertically(
                        animationSpec = railSlideSpecOffset,
                        targetOffsetY = { it },
                    ) + fadeOut(animationSpec = railSlideSpec)
                } else {
                    slideOutHorizontally { fullWidth -> -fullWidth / 2 } +
                            fadeOut(animationSpec = tween(durationMillis = 200))
                }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    val fabShape = FloatingActionButtonDefaults.shape
                    val interactionSource = remember { MutableInteractionSource() }
                    val isPressed by interactionSource.collectIsPressedAsState()
                    val isHovered by interactionSource.collectIsHoveredAsState()

                    val fabIconTint = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        colorScheme.onPrimaryContainer
                    } else {
                        colorScheme.onPrimary
                    }
                    val shadowScale = if (docked) 0.45f else 1f
                    val smallElevationPx = with(density) { (SmallerElevation * shadowScale).toPx() }
                    val baseShadowAlpha = 0.7f
                    val interactiveShadowAlpha = 0.9f
                    val currentShadowRadius = if (isPressed || isHovered) smallElevationPx * 1.5f else smallElevationPx
                    val currentShadowAlpha = if (isPressed || isHovered) interactiveShadowAlpha else baseShadowAlpha
                    val currentShadowColor = colorScheme.scrim.copy(alpha = currentShadowAlpha)
                    val currentYOffsetPx = with(density) { (SmallestSpacing * shadowScale).toPx() }
                    val shadowMarginDp = SmallMediumSpacing

                    Canvas(
                        modifier = Modifier.size(fabDiameter + shadowMarginDp * 2)
                    ) {
                        val fabDiameterPx = with(density) { fabDiameter.toPx() }
                        val insetPx = (size.minDimension - fabDiameterPx) / 2f

                        val outline = fabShape.createOutline(
                            size = Size(fabDiameterPx, fabDiameterPx),
                            layoutDirection = layoutDirection,
                            density = density,
                        )
                        val composePath = Path().apply { addOutline(outline) }
                        drawIntoCanvas { canvas ->
                            val frameworkPaint = android.graphics.Paint().apply {
                                isAntiAlias = true
                                style = android.graphics.Paint.Style.STROKE
                                strokeWidth = with(this@Canvas) { 0.5.dp.toPx() }
                                color = Color.Transparent.toArgb()
                                setShadowLayer(
                                    currentShadowRadius,
                                    0f,
                                    currentYOffsetPx,
                                    currentShadowColor.toArgb()
                                )
                            }
                            canvas.nativeCanvas.save()
                            canvas.nativeCanvas.translate(insetPx, insetPx)
                            canvas.nativeCanvas.drawPath(composePath.asAndroidPath(), frameworkPaint)
                            canvas.nativeCanvas.restore()
                        }
                    }

                    val spool = rememberAddIconSpool(
                        isSearchActive = isSearchActive,
                        isSelectionActive = isSelectionActive,
                        isAddModeActive = isAddModeActive,
                        hasAddModeContent = hasAddModeContent,
                        isFabEnabled = isFabEnabled,
                        delayMillis = if (isSearchActive) 700L else 0L,
                        pressed = isPressed,
                    )

                    FloatingActionButton(
                        onClick = {
                            when {
                                isSelectionActive -> onClearSelection()
                                isSearchActive -> {
                                    onSearchQueryChanged("")
                                    keyboardController?.hide()
                                    onIsSearchActiveChange(false)
                                }
                                else -> onAddModeToggle()
                            }
                        },
                        containerColor = Color.Transparent,
                        shape = fabShape,
                        elevation = FloatingActionButtonDefaults.elevation(NoElevation, NoElevation, NoElevation, NoElevation),
                        interactionSource = interactionSource,
                        modifier = Modifier
                            .size(fabDiameter)
                            .clip(FloatingActionButtonDefaults.shape)
                            .background(colorScheme.primary)
                            .then(
                                if (docked || !hazeEnabled) {
                                    Modifier
                                } else {
                                    Modifier.hazeBlur(
                                        input = HazeInput.Sources(hazeState),
                                        style = fabHazeMaterial(),
                                    )
                                }
                            )
                            .xenonBorder(border = fabBorder, shape = fabShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = if (isSearchActive || isSelectionActive) stringResource(R.string.cancel) else stringResource(R.string.add),
                            tint = if (docked) colorScheme.onPrimary else fabIconTint,
                            modifier = Modifier
                                .rotate(spool.rotationDegrees)
                                .scale(spool.scale)
                        )
                    }
                }
            }
        }
    }
    val verticalIconsAlpha by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 250),
        label = "verticalIconsAlpha"
    )

    var railColumnHeightPx by remember { mutableIntStateOf(0) }
    var railBoxTopPx by remember { mutableFloatStateOf(0f) }
    var railBoxLeftPx by remember { mutableFloatStateOf(0f) }
    var iconColumnTopPx by remember { mutableFloatStateOf(0f) }
    var iconColumnBottomPx by remember { mutableFloatStateOf(0f) }
    var iconColumnLeftPx by remember { mutableFloatStateOf(0f) }
    var iconColumnRightPx by remember { mutableFloatStateOf(0f) }

    val railSafeInsets = WindowInsets.systemBars
        .union(WindowInsets.displayCutout)
        .only(WindowInsetsSides.Vertical + WindowInsetsSides.End)

    val railBottomInset = railSafeInsets.asPaddingValues().calculateBottomPadding()
    val railEndInset = railSafeInsets.asPaddingValues().calculateEndPadding(LocalLayoutDirection.current)
    val contentWindowTopPx = with(density) { contentTopInset.toPx() }
    val railBackdropAlpha by animateFloatAsState(
        targetValue = if (docked && railColumnHeightPx > 0) 1f else 0f,
        animationSpec = tween(durationMillis = 300, easing = EaseInOut),
        label = "railBackdropAlpha"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        if (showRail) Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .then(
                    if (docked) {
                        Modifier
                            .width(dockedWidth + railEndInset)
                            .fillMaxHeight()
                            .onGloballyPositioned { coords ->
                                val pos = coords.positionInRoot()
                                railBoxTopPx = pos.y
                                railBoxLeftPx = pos.x
                            }
                    } else {
                        Modifier
                            .padding(end = LargestPadding)
                            .offset(x = animatedToolbarOffset)
                    }
                )
                .drawBehind {
                    if (docked && railColumnHeightPx > 0 && railBackdropAlpha > 0f) {
                        val bottom = size.height
                        val contentTop = contentWindowTopPx.coerceIn(0f, bottom)
                        val opaque = animatedToolbarColor.copy(
                            alpha = animatedToolbarColor.alpha * railBackdropAlpha
                        )

                        val railWidthPx = dockedWidth.toPx()
                        val topRadius = minOf(railWidthPx / 2f, size.width / 2f)

                        val highestTop = bottom - topRadius
                        if (highestTop <= contentTop) return@drawBehind
                        val iconHalfPx = with(density) { IconSizeExtraLarge.toPx() } / 2f
                        val iconCentreY = iconColumnTopPx + iconHalfPx - railBoxTopPx
                        val containerTop = (iconCentreY - topRadius)
                            .coerceIn(contentTop, highestTop)

                        val container = Path().apply {
                            moveTo(0f, bottom)
                            lineTo(0f, containerTop + topRadius)
                            quadraticTo(
                                x1 = 0f,
                                y1 = containerTop,
                                x2 = topRadius,
                                y2 = containerTop,
                            )
                            lineTo(size.width, containerTop)
                            lineTo(size.width, bottom)
                            close()
                        }
                        drawPath(path = container, color = opaque)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            val verticalContent = @Composable {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(railFabSpacing)
                ) {
                    Crossfade(
                        targetState = Triple(isSelectionActive, isAddModeActive, isSheetModeActive),
                        label = "vertical-toolbar-crossfade"
                    ) { [selectionActive, addModeActive, sheetModeActive] ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(MediumSpacer)
                    ) {
                        when {
                            sheetModeActive -> {
                                contentOverride?.invoke(this)
                            }
                            selectionActive -> {
                                selectionContentOverride?.invoke(this)
                            }
                            addModeActive -> {
                                addModeContentOverride?.invoke(this)
                            }
                            else -> {
                                val verticalSearchTint by animateColorAsState(
                                    targetValue = if (isSearchActive) colorScheme.primary else colorScheme.onSurface,
                                    animationSpec = tween(300),
                                    label = "verticalSearchTint"
                                )
                                if (isSearchEnabled) {
                                    IconButton(
                                        onClick = { onIsSearchActiveChange(!isSearchActive) },
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = if (isSearchActive) {
                                                colorScheme.secondaryContainer
                                            } else {
                                                Color.Transparent
                                            },
                                        ),
                                    ) {
                                        Icon(
                                            Icons.Filled.Search,
                                            contentDescription = stringResource(R.string.search),
                                            tint = verticalSearchTint
                                        )
                                    }
                                }
                                Column(
                                    modifier = Modifier.alpha(verticalIconsAlpha),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    defaultContent?.invoke(iconsAlphaDuration, true)
                                }
                            }
                        }
                    }
                    }
                    fabContent()
                }
            }

            if (docked) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                bottom = MediumLargePadding + railBottomInset,
                                end = railEndInset,
                            )
                            .onSizeChanged { railColumnHeightPx = it.height }
                            .onGloballyPositioned { coords ->
                                val pos = coords.positionInRoot()
                                iconColumnTopPx = pos.y
                                iconColumnBottomPx = pos.y + coords.size.height
                                iconColumnLeftPx = pos.x
                                iconColumnRightPx = pos.x + coords.size.width
                            },
                        contentAlignment = Alignment.BottomCenter,
                    ) {
                        verticalContent()
                    }
                }
            } else {
                VerticalFloatingToolbar(
                    expanded = true,
                    colors = FloatingToolbarDefaults.standardFloatingToolbarColors(animatedToolbarColor),
                    contentPadding = FloatingToolbarDefaults.ContentPadding,
                    modifier = Modifier
                        .then(
                            if (hazeEnabled) {
                                Modifier.hazeBlur(
                                    input = HazeInput.Sources(hazeState),
                                    style = hazeMaterial(),
                                )
                            } else Modifier
                        )
                        .xenonBorder(
                            border = border,
                            shape = FloatingToolbarDefaults.ContainerShape,
                        )
                ) {
                    verticalContent()
                }
            }
        }

        val bottomBarClearance = LocalBottomBarClearance.current
        val barProgress = if (showSearchBarInBottomBar && !docked) {
            1f
        } else {
            textFieldFraction
        }
        val clearance = rememberBarClearance(barProgress)
        SideEffect {
            bottomBarClearance.set(clearance)
        }

        if (showSearchBarInBottomBar) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(
                        end = if (docked) dockedWidth else NoPadding,
                        bottom = animatedBottomPadding.coerceAtLeast(NoPadding),
                    )
                    .offset(y = animatedToolbarOffset)
                    .alpha(animatedToolbarVisibility),
                contentAlignment = Alignment.Center
            ) {
                HorizontalFloatingToolbar(
                    expanded = true,
                    colors = FloatingToolbarDefaults.standardFloatingToolbarColors(animatedToolbarColor),
                    contentPadding = FloatingToolbarDefaults.ContentPadding,
                    modifier = Modifier
                        .graphicsLayer { scaleX = collapseBounce }
                        .height(toolbarHeight)
                        .padding(start = ToolBarHeight / 2)
                        .then(
                            if (docked || !hazeEnabled) {
                                Modifier
                            } else {
                                Modifier.hazeBlur(
                                    input = HazeInput.Sources(hazeState),
                                    style = hazeMaterial(),
                                )
                            }
                        )
                        .xenonBorder(
                            border = border,
                            shape = FloatingToolbarDefaults.ContainerShape,
                        )
                ) {
                    AnimatedVisibility(
                        visible = canShowTextField,
                        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                    ) {
                        XenonTextField(
                            value = currentSearchQuery,
                            enabled = canShowTextField,
                            onValueChange = onSearchQueryChanged,
                            modifier = Modifier
                                .width(maxTextFieldWidth * textFieldWidthFraction.coerceAtLeast(0f))
                                .alpha(textFieldFraction * textFieldFraction)
                                .focusRequester(focusRequester),
                            placeholder = { Text(stringResource(R.string.search)) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { keyboardController?.hide() })
                        )
                    }
                }
            }
        }
    }
}