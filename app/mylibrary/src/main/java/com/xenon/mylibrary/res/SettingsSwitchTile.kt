package com.xenon.mylibrary.res

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import com.xenon.mylibrary.values.BiggerCornerRadius
import com.xenon.mylibrary.values.ExtraLargePadding
import com.xenon.mylibrary.values.LargerPadding
import com.xenon.mylibrary.values.LargestPadding

@Suppress("unused")
@Composable
fun SettingsSwitchTile(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String = "",
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    backgroundColor: Color = Color.Unspecified,
    contentColor: Color = Color.Unspecified,
    subtitleColor: Color = Color.Unspecified,
    mainContextFont: FontFamily? = null,
    subContextFont: FontFamily? = null,
    shape: Shape? = null,
    horizontalPadding: Dp? = null,
    verticalPadding: Dp? = null,
    switchColors: SwitchColors? = null,
    iconSpacing: Dp = ExtraLargePadding,
    tileSpacing: Dp = LargerPadding,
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
    val resolvedSwitchColors =
        switchColors ?: defaults.switchColorsOverride ?: SwitchDefaults.colors()

    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(resolvedShape)
            .background(resolvedBackgroundColor)
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = if (enableRipple) LocalIndication.current else null,
                        onClick = onClick,
                        role = Role.Button
                    )
                } else Modifier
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

        onCheckedChange?.let {
            Spacer(modifier = Modifier.width(tileSpacing))
            Switch(
                checked = checked,
                onCheckedChange = it,
                colors = resolvedSwitchColors,
                thumbContent = {
                    if (checked) {
                        Icon(
                            Icons.Filled.Check,
                            contentDescription = "Checked",
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    } else {
                        Icon(
                            Icons.Filled.Close,
                            contentDescription = "Not Checked",
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                            tint = MaterialTheme.colorScheme.surfaceDim
                        )
                    }
                }
            )
        }
    }
}

@Suppress("unused")
@Composable
fun SettingsSwitchTileContext(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String = "",
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    backgroundColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    subtitleColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    mainContextFont: FontFamily? = null,
    subContextFont: FontFamily? = null,
    shape: Shape = RoundedCornerShape(BiggerCornerRadius),
    horizontalPadding: Dp = LargestPadding,
    verticalPadding: Dp = ExtraLargePadding,
    switchColors: SwitchColors = SwitchDefaults.colors(),
    iconSpacing: Dp = ExtraLargePadding,
    tileSpacing: Dp = LargerPadding,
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
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = if (enableRipple) LocalIndication.current else null,
                        onClick = onClick,
                        role = Role.Button
                    )
                } else Modifier
            )
    ) {
        SettingsSwitchTile(
            title = title,
            subtitle = subtitle,
            checked = checked,
            onCheckedChange = onCheckedChange,
            onClick = null,
            icon = icon,
            backgroundColor = Color.Transparent,
            contentColor = contentColor,
            subtitleColor = subtitleColor,
            mainContextFont = mainContextFont,
            subContextFont = subContextFont,
            shape = RectangleShape,
            horizontalPadding = horizontalPadding,
            verticalPadding = verticalPadding,
            switchColors = switchColors,
            iconSpacing = iconSpacing,
            tileSpacing = tileSpacing,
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
