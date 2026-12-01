package com.xenon.mylibrary.res

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import com.xenon.mylibrary.theme.QuicksandTitleVariable
import com.xenon.mylibrary.values.ExtraLargeIconSize
import com.xenon.mylibrary.values.ExtraLargePadding
import com.xenon.mylibrary.values.IconSizeExtraLarge
import com.xenon.mylibrary.values.IconSizeMedium
import com.xenon.mylibrary.values.SmallerSmallStroke

@Suppress("unused")
@Composable
fun SettingsGoogleTile(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String? = null,
    profilePictureUrl: String? = null,
    isSignedIn: Boolean = false,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    backgroundColor: Color = Color.Unspecified,
    contentColor: Color = Color.Unspecified,
    subtitleColor: Color = Color.Unspecified,
    mainContextFont: FontFamily = QuicksandTitleVariable,
    subContextFont: FontFamily = QuicksandTitleVariable,
    arrowColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    shape: Shape? = null,
    horizontalPadding: Dp? = null,
    verticalPadding: Dp? = null,
    iconContentDescription: String = "Profile picture",
    noAccIcon: Painter,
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

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(resolvedShape)
            .background(resolvedBackgroundColor)
            .combinedClickable(
                onClick = { onClick?.invoke() },
                onLongClick = { onLongClick?.invoke() },
                role = Role.Button,
                enabled = onClick != null || onLongClick != null
            )
            .padding(horizontal = resolvedHorizontalPadding, vertical = resolvedVerticalPadding)
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(ExtraLargePadding)
    ) {
        Box(contentAlignment = Alignment.Center) {
            GoogleProfilBorder(
                isSignedIn = isSignedIn,
                modifier = Modifier.size(IconSizeExtraLarge),
                strokeWidth = SmallerSmallStroke
            )
            GoogleProfilePicture(
                noAccIcon = noAccIcon,
                profilePictureUrl = profilePictureUrl,
                contentDescription = iconContentDescription,
                modifier = Modifier.size(ExtraLargeIconSize)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = mainContextFont,
                color = resolvedContentColor
            )
            if (!subtitle.isNullOrEmpty()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = subContextFont,
                    color = resolvedSubtitleColor
                )
            }
        }

        Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = "Navigate",
            tint = arrowColor,
            modifier = Modifier.size(IconSizeMedium)
        )
    }
}
