@file:Suppress("unused")

package com.xenon.mylibrary.res

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

enum class TilePosition { Standalone, First, Inner, Last }

val LocalTilePosition = staticCompositionLocalOf { TilePosition.Standalone }
interface SettingsGroupScope {
    fun item(content: @Composable () -> Unit)
}

private class SettingsGroupScopeImpl : SettingsGroupScope {
    val items = mutableListOf<@Composable () -> Unit>()

    override fun item(content: @Composable () -> Unit) {
        items.add(content)
    }
}

@Composable
fun SettingsGroup(
    modifier: Modifier = Modifier,
    content: @Composable SettingsGroupScope.() -> Unit,
) {
    val scope = SettingsGroupScopeImpl()
    scope.content()
    val items = scope.items
    val defaults = LocalSettingsDefaults.current.resolved()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(defaults.innerGroupSpacing),
    ) {
        items.forEachIndexed { index, item ->
            val position = when {
                items.size == 1 -> TilePosition.Standalone
                index == 0 -> TilePosition.First
                index == items.size - 1 -> TilePosition.Last
                else -> TilePosition.Inner
            }
            CompositionLocalProvider(LocalTilePosition provides position) {
                item()
            }
        }
    }
}

@Composable
@ReadOnlyComposable
fun tileShape(position: TilePosition = LocalTilePosition.current): Shape {
    val defaults = LocalSettingsDefaults.current.resolved()

    val override = defaults.tileShapeOverride
    if (override != null) return override

    if (!defaults.useGroupStyling) {
        return RoundedCornerShape(defaults.outerGroupRadius)
    }

    val outer = defaults.outerGroupRadius
    val inner = defaults.innerGroupRadius
    return when (position) {
        TilePosition.Standalone -> RoundedCornerShape(outer)
        TilePosition.First -> RoundedCornerShape(
            topStart = outer,
            topEnd = outer,
            bottomStart = inner,
            bottomEnd = inner,
        )
        TilePosition.Last -> RoundedCornerShape(
            topStart = inner,
            topEnd = inner,
            bottomStart = outer,
            bottomEnd = outer,
        )
        TilePosition.Inner -> RoundedCornerShape(inner)
    }
}
