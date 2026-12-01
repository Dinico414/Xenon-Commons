@file:Suppress("unused")

package com.xenon.mylibrary

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import com.xenon.mylibrary.theme.LocalDeviceConfig
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

enum class DrawerMode {
    Overlay,
    Pinned;

    companion object {
        @Deprecated("Renamed to Pinned", ReplaceWith("DrawerMode.Pinned"))
        val Implemented: DrawerMode get() = Pinned

        @Deprecated("Renamed to Pinned", ReplaceWith("DrawerMode.Pinned"))
        val Docked: DrawerMode get() = Pinned
    }
}
val DrawerDockedBreakpoint: Dp = 600.dp

/**
 * - below 600dp   overlay only
 * - 600-1000dp    both presentations, toggle available
 * - 1000dp and up pinned only
 */
val DrawerAlwaysPinnedBreakpoint: Dp = 1000.dp

val LocalPinnedDrawerInset = compositionLocalOf { 0.dp }

val LocalPinnedDrawerFraction = compositionLocalOf { 0f }

@Stable
class BottomBarClearance internal constructor() {
    var value: Dp by mutableStateOf(0.dp)
        internal set

    internal fun set(to: Dp) {
        value = to
    }
}

val LocalBottomBarClearance = compositionLocalOf { BottomBarClearance() }

val LocalContentSpansBothPanels = compositionLocalOf { false }

private const val HalfOpenFraction = 0.5f

private val DrawerSpring = spring<Float>(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = Spring.StiffnessMediumLow,
)

@Stable
class AdaptiveDrawerState internal constructor(
    initialMode: DrawerMode = DrawerMode.Overlay,
    initiallyOpen: Boolean = false,
) {
    var currentMode: DrawerMode by mutableStateOf(initialMode)
        internal set
    var alwaysPinned: Boolean by mutableStateOf(false)
        internal set
    val isLockedPinned: Boolean
        get() = alwaysPinned

    private val anchor = Animatable(if (initiallyOpen) 1f else 0f)
    private val pinAnchor = Animatable(
        if (initiallyOpen && initialMode == DrawerMode.Pinned) 1f else 0f
    )
    private val styleAnchor = Animatable(
        if (initiallyOpen && initialMode == DrawerMode.Pinned) 1f else 0f
    )

    val fraction: Float get() = anchor.value
    val pinFraction: Float get() = pinAnchor.value
    val styleFraction: Float get() = styleAnchor.value
    val isOpen: Boolean get() = anchor.value >= HalfOpenFraction

    private suspend fun animateBoth(reveal: Float, pin: Float) = coroutineScope {
        launch { anchor.animateTo(reveal, DrawerSpring) }
        launch { pinAnchor.animateTo(pin, DrawerSpring) }
    }

    val isPinned: Boolean get() = (currentMode == DrawerMode.Pinned) && isOpen

    @Deprecated("Renamed to isPinned", ReplaceWith("isPinned"))
    val isImplemented: Boolean get() = isPinned
    val isOverlay: Boolean get() = (currentMode == DrawerMode.Overlay) && isOpen

    var isSuspendedForSheet: Boolean by mutableStateOf(false)
        internal set

    /**
     * Still configured as a pinned drawer, even while it is slid away for a sheet.
     *
     * Use this for anything that must not change when a sheet opens - the docked surface
     * colour, the split-navigation hinge spacer, the FAB side. For "is the drawer actually
     * occupying its column right now", use [occupiesStartEdge] or [isPinned]; those go false
     * while suspended, which is exactly what a layout that re-flows around the sheet wants.
     */
    val isPinnedIgnoringSuspension: Boolean
        get() = currentMode == DrawerMode.Pinned && pinAnchor.value >= HalfOpenFraction

    /**
     * True while the drawer is really sitting in its column and therefore owns the window's
     * start edge.
     *
     * False in both of the cases where the edge is free again: the drawer is an overlay, or it
     * is a pinned drawer that [suspendForSheet] has slid off-screen. Content hosted to the right
     * of the drawer (an editor sheet, for instance) uses this to decide whether to suppress its
     * own start window inset - testing [isPinnedIgnoringSuspension] there keeps the inset
     * suppressed after the drawer has gone, leaving the content under the system bar.
     */
    val occupiesStartEdge: Boolean
        get() = isPinnedIgnoringSuspension && !isSuspendedForSheet

    val suspensionFraction: Float get() = suspendAnchor.value

    private val suspendAnchor = Animatable(0f)


    suspend fun suspendForSheet() {
        if (isSuspendedForSheet) return
        isSuspendedForSheet = true
        if (currentMode == DrawerMode.Pinned) {
            coroutineScope {
                launch { anchor.animateTo(0f, DrawerSpring) }
                launch { suspendAnchor.animateTo(1f, DrawerSpring) }
            }
        }
    }
    suspend fun restoreFromSheet() {
        if (!isSuspendedForSheet) return
        isSuspendedForSheet = false
        if (currentMode == DrawerMode.Pinned) {
            coroutineScope {
                launch { anchor.animateTo(1f, DrawerSpring) }
                launch { pinAnchor.animateTo(1f, DrawerSpring) }
                launch { suspendAnchor.animateTo(0f, DrawerSpring) }
            }
        }
    }

    suspend fun openOverlay() {
        currentMode = DrawerMode.Overlay
        styleAnchor.snapTo(0f)
        animateBoth(reveal = 1f, pin = 0f)
    }

    suspend fun pin() {
        currentMode = DrawerMode.Pinned
        styleAnchor.snapTo(1f)
        animateBoth(reveal = 1f, pin = 1f)
    }

    @Deprecated("Renamed to pin()", ReplaceWith("pin()"))
    suspend fun implement() = pin()

    suspend fun open() {
        animateBoth(reveal = 1f, pin = if (currentMode == DrawerMode.Pinned) 1f else 0f)
    }

    suspend fun close() {
        if (isLockedPinned) return
        val leavingPinned = currentMode == DrawerMode.Pinned

        if (leavingPinned) {
            coroutineScope {
                launch { pinAnchor.animateTo(0f, DrawerSpring) }
                launch { anchor.animateTo(0f, DrawerSpring) }
            }
            currentMode = DrawerMode.Overlay
            styleAnchor.snapTo(0f)
        } else {
            currentMode = DrawerMode.Overlay
            animateBoth(reveal = 0f, pin = 0f)
            styleAnchor.snapTo(0f)
        }
    }

    suspend fun toggleAdaptive(isWideScreen: Boolean = true) {
        if (isOpen) close() else openOverlay()
    }

    suspend fun showOverlay() {
        if (isOpen && currentMode == DrawerMode.Pinned) {
            animateBoth(reveal = 1f, pin = 0f)
            currentMode = DrawerMode.Overlay
        } else {
            currentMode = DrawerMode.Overlay
            if (isOpen) {
                animateBoth(reveal = 1f, pin = 0f)
            } else {
                openOverlay()
            }
        }
    }
    internal suspend fun snapPinned() {
        if (currentMode == DrawerMode.Pinned && isOpen) return
        currentMode = DrawerMode.Pinned
        anchor.snapTo(1f)
        pinAnchor.snapTo(1f)
        styleAnchor.snapTo(1f)
    }

    /**
     * Instantly drops a pinned drawer, for use when the *layout* changes rather than when the user
     * dismisses it.
     *
     * Must not animate: an orientation change or window resize re-lays-out the whole screen, so a
     * spring transition would visibly lag behind the new layout. The layout only ever states the
     * end state here.
     */
    internal suspend fun clearPinnedImmediately() {
        if (isLockedPinned || isSuspendedForSheet) return
        currentMode = DrawerMode.Overlay
        anchor.snapTo(0f)
        pinAnchor.snapTo(0f)
        styleAnchor.snapTo(0f)
    }

    /**
     * Runtime guard for the *current* window: a pinned drawer is only valid while the window is
     * genuinely wide enough to show it beside the content.
     *
     * This must be re-evaluated on every width / orientation change. A configuration change
     * recreates the composition, and [AdaptiveDrawerStateSaver] restores `currentMode` from
     * `rememberSaveable` — so without this guard a drawer pinned in landscape would be restored as
     * pinned in portrait, where it can never be a legitimate presentation.
     *
     * Snaps rather than animates — see [clearPinnedImmediately].
     */
    internal suspend fun enforceCanPin(canPin: Boolean) {
        if (canPin) return
        if (currentMode != DrawerMode.Pinned) return
        clearPinnedImmediately()
    }
    suspend fun togglePinned() {
        if (isLockedPinned) return
        when {
            isPinned -> close()
            isOverlay -> {
                close()
                pin()
            }
            else -> pin()
        }
    }

    fun canPinAt(width: Dp): Boolean = isDrawerPinnableWidth(width)

    suspend fun toggle() {
        if (isOpen) close() else open()
    }

    internal suspend fun dragTo(value: Float) {
        val clamped = value.coerceIn(0f, 1f)
        anchor.snapTo(clamped)
        pinAnchor.snapTo(0f)
    }

    internal suspend fun settle(target: Float) {
        if (isLockedPinned) {
            anchor.snapTo(1f)
            pinAnchor.snapTo(1f)
            return
        }
        if (target >= HalfOpenFraction) open() else close()
    }
}

private val AdaptiveDrawerStateSaver = Saver<AdaptiveDrawerState, Pair<Boolean, String>>(
    save = { Pair(it.isOpen, it.currentMode.name) },
) { (isOpen, modeName) ->
    val mode = runCatching { DrawerMode.valueOf(modeName) }.getOrDefault(DrawerMode.Overlay)
    AdaptiveDrawerState(initialMode = mode, initiallyOpen = isOpen)
}

@Composable
fun rememberAdaptiveDrawerState(
    initialMode: DrawerMode = DrawerMode.Overlay,
    initiallyOpen: Boolean = false,
): AdaptiveDrawerState =
    rememberSaveable(saver = AdaptiveDrawerStateSaver) {
        AdaptiveDrawerState(initialMode = initialMode, initiallyOpen = initiallyOpen)
    }

fun isDrawerPinnableWidth(width: Dp): Boolean = width >= DrawerDockedBreakpoint

@Composable
fun AdaptiveDrawerLayout(
    modifier: Modifier = Modifier,
    mode: DrawerMode? = null,
    state: AdaptiveDrawerState = rememberAdaptiveDrawerState(),
    drawerWidth: Dp = 360.dp,
    isSpannedMode: Boolean? = null,
    spannedHingeGap: Dp? = null,
    scrimColor: Color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.32f),
    blurBehindOverlay: Boolean = true,
    drawerHazeEnabled: Boolean = true,
    bottomBar: (@Composable () -> Unit)? = null,
    drawerContent: @Composable (mode: DrawerMode) -> Unit,
    content: @Composable () -> Unit,
    overlayContent: (@Composable () -> Unit)? = null,
    isOverlayDisabled: Boolean = false,
) {
    val deviceConfig = LocalDeviceConfig.current
    val activeSpanned = isSpannedMode ?: deviceConfig.isSpannedMode
    val activeHingeGap = spannedHingeGap ?: deviceConfig.hingeGapDp

    val scope = rememberCoroutineScope()

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val totalWidth = maxWidth
        val effectiveMode = mode ?: state.currentMode
        val drawerStateLocked = state.isLockedPinned

        // Re-checked whenever the measured width changes (rotation, window resize, fold/unfold).
        // Spanned layouts are exempt: their two panels are pinned by design regardless of the
        // single-panel breakpoint.
        LaunchedEffect(totalWidth, activeSpanned) {
            if (!activeSpanned && !isDrawerPinnableWidth(totalWidth)) {
                state.enforceCanPin(false)
            }
        }

        val pinnedDrawerWidth = if (activeSpanned) {
            ((totalWidth - activeHingeGap) / 2f).coerceAtLeast(0.dp)
        } else {
            drawerWidth
        }

        val pinnedContentInset = if (activeSpanned) {
            ((totalWidth + activeHingeGap) / 2f).coerceAtLeast(0.dp)
        } else {
            drawerWidth
        }

        LaunchedEffect(isOverlayDisabled) {
            if (isOverlayDisabled && state.isOverlay) {
                state.close()
            }
        }

        val targetPinned = drawerStateLocked || effectiveMode == DrawerMode.Pinned

        val reveal = state.fraction

        val pin = when {
            mode != null -> if (targetPinned) 1f else 0f
            drawerStateLocked -> 1f
            else -> state.pinFraction
        }

        val effectivePin = pin * (1f - state.suspensionFraction)

        val activeDrawerWidth = lerp(drawerWidth, pinnedDrawerWidth, effectivePin)
        val activeContentInset = lerp(0.dp, pinnedContentInset, effectivePin)
        val drawerWidthPx = with(LocalDensity.current) { activeDrawerWidth.toPx() }

        val drawerOffset = -(1f - reveal) * drawerWidthPx

        val easedReveal = EaseOut.transform(reveal.coerceIn(0f, 1f))
        val scrimAlpha = if (effectivePin > 0f) 0f else easedReveal

        val hazeState = remember { HazeState() }
        val blurActive = drawerHazeEnabled && blurBehindOverlay && scrimAlpha > 0f

        // The style block reads snapshot state through rememberUpdatedState, so the scrim opacity
        // updates each frame without recomposing. A Style built inline would compare by identity
        // and be re-installed on every node on each composition.
        val currentScrimAlpha = rememberUpdatedState(scrimAlpha.coerceIn(0f, 1f))
        val ultraThinMaterial = HazeMaterials.ultraThin()
        val scrimBlurStyle = remember(ultraThinMaterial) {
            ultraThinMaterial.then {
                alpha(currentScrimAlpha.value)
            }
        }

        val bottomBarClearance = remember { BottomBarClearance() }

        CompositionLocalProvider(LocalBottomBarClearance provides bottomBarClearance) {
        Box(modifier = Modifier.fillMaxSize()) {
            val canDragOpen = !targetPinned && !isOverlayDisabled && reveal < 1f

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = activeContentInset)
                    .then(if (blurActive) Modifier.hazeSource(hazeState) else Modifier)
                    .then(
                        if (canDragOpen) {
                            Modifier.drawerDragHandle(state, drawerWidthPx, scope)
                        } else {
                            Modifier
                        }
                    ),
            ) {
                CompositionLocalProvider(LocalPinnedDrawerInset provides activeContentInset) {
                    content()
                }
            }

            overlayContent?.let { overlay ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = activeContentInset),
                ) {
                    overlay()
                }
            }

            bottomBar?.let { bar ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = activeContentInset)
                        .then(if (blurActive) Modifier.hazeSource(hazeState) else Modifier),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    CompositionLocalProvider(
                        LocalPinnedDrawerInset provides activeContentInset
                    ) {
                        bar()
                    }
                }
            }

            if (scrimAlpha > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .then(
                            if (blurActive) {
                                Modifier.hazeBlur(
                                    input = HazeInput.Sources(hazeState),
                                    style = scrimBlurStyle,
                                )
                            } else {
                                Modifier
                            }
                        )
                        .background(scrimColor.copy(alpha = scrimColor.alpha * scrimAlpha))
                        .pointerInput(Unit) {
                            detectTapGestures { scope.launch { state.close() } }
                        },
                )
            }

            Box(
                modifier = Modifier
                    .width(activeDrawerWidth)
                    .fillMaxHeight()
                    .offset { IntOffset(drawerOffset.roundToInt(), 0) }
                    .then(
                        if (effectivePin > 0f) Modifier
                        else Modifier.drawerDragHandle(state, drawerWidthPx, scope)
                    ),
            ) {
                CompositionLocalProvider(LocalPinnedDrawerFraction provides state.styleFraction) {
                    drawerContent(effectiveMode)
                }
            }

            BackHandler(enabled = !targetPinned && state.isOpen) {
                scope.launch { state.close() }
            }
        }
        }
    }
}

private val EdgeSwipeWidth: Dp = 24.dp

private fun Modifier.drawerDragHandle(
    state: AdaptiveDrawerState,
    drawerWidthPx: Float,
    scope: CoroutineScope,
): Modifier = pointerInput(state, drawerWidthPx) {
    var startFraction = 0f
    var dragged = 0f

    detectHorizontalDragGestures(
        onDragStart = {
            startFraction = state.fraction
            dragged = 0f
        },
        onDragEnd = { scope.launch { state.settle(startFraction + (dragged / drawerWidthPx)) } },
        onDragCancel = { scope.launch { state.settle(startFraction + (dragged / drawerWidthPx)) } },
    ) { change, dragAmount ->
        change.consume()
        dragged += dragAmount
        scope.launch { state.dragTo(startFraction + (dragged / drawerWidthPx)) }
    }
}
