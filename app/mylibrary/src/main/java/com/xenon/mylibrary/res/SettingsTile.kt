package com.xenon.mylibrary.res

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xenon.mylibrary.values.BiggerCornerRadius
import com.xenon.mylibrary.values.ExtraLargePadding
import com.xenon.mylibrary.values.LargestPadding
import com.xenon.mylibrary.values.MediumPadding

@Suppress("unused")
@Composable
fun SettingsTile(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String = "",
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    showArrow: Boolean = false,
    showTrailingIcon: Boolean = showArrow,
    arrowColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    trailingIcon: (@Composable () -> Unit)? = null,
    backgroundColor: Color = Color.Unspecified,
    contentColor: Color = Color.Unspecified,
    subtitleColor: Color = Color.Unspecified,
    mainContextFont: FontFamily? = null,
    subContextFont: FontFamily? = null,
    shape: Shape? = null,
    horizontalPadding: Dp? = null,
    verticalPadding: Dp? = null,
    iconSpacing: Dp = ExtraLargePadding,
    enableRipple: Boolean = true,
) {
    val defaults = LocalSettingsDefaults.current.resolved()
    val resolvedShape = shape ?: tileShape()
    val resolvedBackgroundColor =
        if (backgroundColor == Color.Unspecified) defaults.tileBackgroundColor else backgroundColor
    val resolvedContentColor =
        if (contentColor == Color.Unspecified) defaults.tileContentColor else contentColor
    val resolvedSubtitleColor =
        if (subtitleColor == Color.Unspecified) defaults.tileSubtitleColor else subtitleColor
    val resolvedHorizontalPadding = horizontalPadding ?: defaults.tileHorizontalPadding
    val resolvedVerticalPadding = verticalPadding ?: defaults.tileVerticalPadding

    val interactionSource = remember { MutableInteractionSource() }
    val actualTrailingIcon: (@Composable () -> Unit)? = trailingIcon ?: if (showArrow || showTrailingIcon) {
        {
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = "Navigate",
                tint = arrowColor,
                modifier = Modifier.size(24.dp),
            )
        }
    } else null

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(resolvedShape)
            .background(resolvedBackgroundColor)
            .combinedClickable(
                interactionSource = interactionSource,
                indication = if (enableRipple) LocalIndication.current else null,
                enabled = onClick != null || onLongClick != null,
                onClick = { onClick?.invoke() },
                onLongClick = { onLongClick?.invoke() },
                role = Role.Button
            )
            .padding(horizontal = resolvedHorizontalPadding, vertical = resolvedVerticalPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon?.invoke()

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = iconSpacing)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = mainContextFont,
                color = resolvedContentColor
            )
            if (subtitle.isNotEmpty()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = subContextFont,
                    color = resolvedSubtitleColor
                )
            }
        }

        actualTrailingIcon?.let {
            Spacer(modifier = Modifier.width(MediumPadding))
            it()
        }
    }
}

@Suppress("unused")
@Composable
fun SettingsTileContext(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String = "",
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    showArrow: Boolean = false,
    showTrailingIcon: Boolean = showArrow,
    arrowColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    trailingIcon: (@Composable () -> Unit)? = null,
    backgroundColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    subtitleColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    mainContextFont: FontFamily? = null,
    subContextFont: FontFamily? = null,
    shape: Shape = RoundedCornerShape(BiggerCornerRadius),
    horizontalPadding: Dp = LargestPadding,
    verticalPadding: Dp = ExtraLargePadding,
    iconSpacing: Dp = ExtraLargePadding,
    enableRipple: Boolean = true,
    showContext: Boolean = true,
    contextContent: @Composable () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(backgroundColor)
            .combinedClickable(
                interactionSource = interactionSource,
                indication = if (enableRipple) LocalIndication.current else null,
                enabled = onClick != null || onLongClick != null,
                onClick = { onClick?.invoke() },
                onLongClick = { onLongClick?.invoke() },
                role = Role.Button
            )
    ) {
        SettingsTile(
            title = title,
            subtitle = subtitle,
            onClick = null,
            onLongClick = null,
            icon = icon,
            showArrow = showArrow,
            showTrailingIcon = showTrailingIcon,
            arrowColor = arrowColor,
            trailingIcon = trailingIcon,
            backgroundColor = Color.Transparent,
            contentColor = contentColor,
            subtitleColor = subtitleColor,
            mainContextFont = mainContextFont,
            subContextFont = subContextFont,
            shape = androidx.compose.ui.graphics.RectangleShape,
            horizontalPadding = horizontalPadding,
            verticalPadding = verticalPadding,
            iconSpacing = iconSpacing,
            enableRipple = false
        )
        AnimatedVisibility(
            visible = showContext,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            contextContent()
        }
    }
}
