@file:Suppress("unused")

package com.xenon.mylibrary.res

import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xenon.mylibrary.values.SmallestStroke

@Immutable
data class XenonBorder(
    val enabled: Boolean = false,
    val width: Dp = SmallestStroke,
    val color: Color = Color.Unspecified,
    val alpha: Float = 1f,
) {
    val isVisible: Boolean
        get() = enabled && width > 0.dp && alpha > 0f

    companion object {
        val Disabled: XenonBorder = XenonBorder()

        val Hairline: XenonBorder = XenonBorder(enabled = true, alpha = 0.15f)
    }
}

@Composable
fun Modifier.xenonBorder(
    border: XenonBorder,
    shape: Shape,
): Modifier {
    if (!border.isVisible) return this

    val base = if (border.color == Color.Unspecified) {
        MaterialTheme.colorScheme.outline
    } else {
        border.color
    }
    val resolvedColor = base.copy(alpha = base.alpha * border.alpha.coerceIn(0f, 1f))

    return this.border(width = border.width, color = resolvedColor, shape = shape)
}
