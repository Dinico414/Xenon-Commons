package com.xenon.mylibrary.res

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.xenon.mylibrary.theme.QuicksandTitleVariable
import com.xenon.mylibrary.values.ExtraLargerCornerRadius
import com.xenon.mylibrary.values.LargeMediumPadding
import com.xenon.mylibrary.values.LargestPadding
import com.xenon.mylibrary.values.MediumPadding
import com.xenon.mylibrary.values.MinTouchTargetSize
import com.xenon.mylibrary.values.NoSpacing
import com.xenon.mylibrary.values.SmallElevation
import com.xenon.mylibrary.values.SmallPadding
import com.xenon.mylibrary.values.SmallSpacing
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.materials.HazeMaterials
import kotlin.math.roundToInt

private const val ExpandedScaleTarget = 1f
private const val ClosedScaleTarget = 0.8f
private const val ExpandedAlphaTarget = 1f
private const val ClosedAlphaTarget = 0f

private fun alignmentToTransformOrigin(alignment: Alignment): TransformOrigin {
    val pivotX = when (alignment) {
        Alignment.TopStart, Alignment.CenterStart, Alignment.BottomStart -> 0f
        Alignment.TopEnd, Alignment.CenterEnd, Alignment.BottomEnd -> 1f
        else -> 0.5f
    }
    val pivotY = when (alignment) {
        Alignment.TopStart, Alignment.TopCenter, Alignment.TopEnd -> 0f
        Alignment.BottomStart, Alignment.BottomCenter, Alignment.BottomEnd -> 1f
        else -> 0.5f
    }
    return TransformOrigin(pivotX, pivotY)
}

data class MenuItem(
    val text: String,
    val onClick: () -> Unit,
    val leadingIcon: (@Composable () -> Unit)? = null,
    val trailingIcon: (@Composable () -> Unit)? = null,
    val dismissOnClick: Boolean = true,
    val textColor: Color? = null,
    val containerColor: Color? = null,
)

@Composable
fun XenonDropDown(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    items: List<MenuItem>,
    hazeState: HazeState?,
    offsetY: Dp = NoSpacing,
    offsetX: Dp = NoSpacing,
    anchorPos: Offset? = null,
    radius: Dp = ExtraLargerCornerRadius,
    widthMin: Dp = 150.dp,
    widthMax: Dp = 280.dp,
    shadowElevation: Dp = SmallElevation,
    alignment: Alignment = Alignment.TopEnd,
    maxLines: Int = 1,
    mainContextFont: FontFamily = QuicksandTitleVariable,
    containerColor: Color = colorScheme.surfaceContainer,
    hazeStyle: HazeBlurStyle? = null,
) {
    val expandedState = remember { MutableTransitionState(false) }
    expandedState.targetState = expanded

    var menuSize by remember { mutableStateOf(IntSize.Zero) }
    var parentPos by remember { mutableStateOf(Offset.Zero) }

    // Detect our own anchor position automatically
    Box(
        Modifier.onGloballyPositioned { parentPos = it.positionInRoot() }
    )

    if (expandedState.currentState || expandedState.targetState) {
        val density = LocalDensity.current
        // `LocalWindowInfo.current.containerSize` rather than `LocalConfiguration.screenWidthDp`:
        // the configuration reports the *display* in dp, which is the wrong frame of reference in
        // multi-window, split-screen and freeform. The menu is clamped against this box, so using
        // the display size could place it outside the app's own window. The window size is already
        // in pixels, so no density conversion is needed here.
        val windowSize = LocalWindowInfo.current.containerSize
        val screenWidthPx = windowSize.width.toFloat()
        val screenHeightPx = windowSize.height.toFloat()
        val marginPx = with(density) { LargestPadding.toPx() }

        val actualAnchor = anchorPos ?: parentPos

        Popup(
            alignment = Alignment.TopStart,
            offset = with(density) {
                val touchX = actualAnchor.x + offsetX.toPx()
                val touchY = actualAnchor.y + offsetY.toPx()

                val mWidth = if (menuSize.width > 0) menuSize.width.toFloat() else widthMax.toPx()
                val mHeight = if (menuSize.height > 0) menuSize.height.toFloat() else (items.size * MinTouchTargetSize.toPx()) + MediumPadding.toPx()

                val pivotX = when (alignment) {
                    Alignment.TopStart, Alignment.CenterStart, Alignment.BottomStart -> 0f
                    Alignment.TopEnd, Alignment.CenterEnd, Alignment.BottomEnd -> 1f
                    else -> 0.5f
                }
                val pivotY = when (alignment) {
                    Alignment.TopStart, Alignment.TopCenter, Alignment.TopEnd -> 0f
                    Alignment.BottomStart, Alignment.BottomCenter, Alignment.BottomEnd -> 1f
                    else -> 0.5f
                }

                var targetAbsX = touchX - (mWidth * pivotX)
                var targetAbsY = touchY - (mHeight * pivotY)

                // Clamp to screen edges with margin
                targetAbsX = targetAbsX.coerceIn(marginPx, (screenWidthPx - mWidth - marginPx).coerceAtLeast(marginPx))
                targetAbsY = targetAbsY.coerceIn(marginPx, (screenHeightPx - mHeight - marginPx).coerceAtLeast(marginPx))

                // Popup offset is relative to the anchor position
                val finalRelX = targetAbsX - parentPos.x
                val finalRelY = targetAbsY - parentPos.y

                IntOffset(finalRelX.roundToInt(), finalRelY.roundToInt())
            },
            onDismissRequest = onDismissRequest,
            properties = PopupProperties(focusable = true),
        ) {
            @Suppress("DEPRECATION")
            val transition = updateTransition(expandedState, label = "DropDownMenu")

            val scale by transition.animateFloat(
                label = "scale",
                transitionSpec = {
                    if (false isTransitioningTo true) {
                        tween(durationMillis = 120, easing = LinearOutSlowInEasing)
                    } else {
                        tween(durationMillis = 75, easing = FastOutLinearInEasing)
                    }
                },
            ) { if (it) ExpandedScaleTarget else ClosedScaleTarget }

            val alpha by transition.animateFloat(
                label = "alpha",
                transitionSpec = {
                    if (false isTransitioningTo true) {
                        tween(durationMillis = 30, easing = LinearOutSlowInEasing)
                    } else {
                        tween(durationMillis = 75, easing = FastOutLinearInEasing)
                    }
                },
            ) { if (it) ExpandedAlphaTarget else ClosedAlphaTarget }

            val transformOrigin = remember(alignment) { alignmentToTransformOrigin(alignment) }

            Column(
                modifier = Modifier
                    .onSizeChanged { menuSize = it }
                    .widthIn(min = widthMin, max = widthMax)
                    .width(IntrinsicSize.Max)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.alpha = alpha
                        this.transformOrigin = transformOrigin
                    }
                    .shadow(shadowElevation, RoundedCornerShape(radius))
                    .clip(RoundedCornerShape(radius))
                    .background(containerColor)
                    .then(
                        if (hazeState != null) {
                            // The dropdown renders in a separate Popup window, so the state's
                            // sources live in the window behind. Backdrop only samples this
                            // window, so Sources is the correct input here.
                            Modifier.hazeBlur(
                                input = HazeInput.Sources(hazeState),
                                style = hazeStyle ?: HazeMaterials.ultraThin(),
                            )
                        } else Modifier
                    )
                    .padding(SmallPadding),
                verticalArrangement = Arrangement.spacedBy(SmallSpacing)
            ) {
                items.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = item.text,
                                fontFamily = mainContextFont,
                                color = item.textColor ?: Color.Unspecified,
                                maxLines = maxLines,
                            )
                        },
                        onClick = {
                            item.onClick()
                            if (item.dismissOnClick) onDismissRequest()
                        },
                        leadingIcon = item.leadingIcon,
                        trailingIcon = item.trailingIcon,
                        colors = MenuDefaults.itemColors(
                            textColor = item.textColor ?: colorScheme.onSurface,
                            leadingIconColor = item.textColor ?: colorScheme.onSurfaceVariant,
                            trailingIconColor = item.textColor ?: colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(radius - SmallSpacing))
                            .then(
                                if (item.containerColor != null) {
                                    Modifier.background(item.containerColor)
                                } else Modifier
                            ),
                        contentPadding = if (item.trailingIcon != null) {
                            MenuDefaults.DropdownMenuItemContentPadding
                        } else {
                            PaddingValues(horizontal = LargeMediumPadding, vertical = MediumPadding)
                        },
                    )
                }
            }
        }
    }
}