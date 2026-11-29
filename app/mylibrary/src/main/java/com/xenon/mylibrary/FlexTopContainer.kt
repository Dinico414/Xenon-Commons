package com.xenon.mylibrary

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xenon.mylibrary.values.HugerSpacing

@Composable
fun FlexTopContainer(
    modifier: Modifier = Modifier,
    collapsedHeight: Dp = HugerSpacing,
    expandedHeight: Dp = LocalConfiguration.current.screenHeightDp.dp.times(0.3f),
    collapsedByDefault: Boolean = false,
    expandable: Boolean = true,
    expandedContainerColor: Color = MaterialTheme.colorScheme.surfaceDim,
    collapsedContainerColor: Color = MaterialTheme.colorScheme.surfaceDim,
    headerContent: @Composable (fraction: Float) -> Unit = {},
    horizontalInsets: PaddingValues = PaddingValues(),
    content: @Composable (paddingValues: PaddingValues) -> Unit,
) {
    val localDensity = LocalDensity.current

    val expandedHeight = if (expandable) expandedHeight else collapsedHeight

    val fullyCollapsedOffset = remember(collapsedHeight, expandedHeight) {
        with(localDensity) { (collapsedHeight - expandedHeight).toPx() }
    }

    val topAppBarState = rememberTopAppBarState(
        initialHeightOffset = if (collapsedByDefault && expandable) fullyCollapsedOffset else 0f
    )


    val scrollBehavior: TopAppBarScrollBehavior = if (collapsedByDefault && expandable) {
        TopAppBarDefaults.enterAlwaysScrollBehavior(topAppBarState)
    } else {
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(topAppBarState)
    }

    val fraction = if (expandable) scrollBehavior.state.collapsedFraction else 1f

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeTopAppBar(
                title = { },
                navigationIcon = { },
                actions = { },
                collapsedHeight = collapsedHeight,
                expandedHeight = expandedHeight,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = expandedContainerColor,
                    scrolledContainerColor = collapsedContainerColor
                ),
                scrollBehavior = scrollBehavior,
                windowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top),
                modifier = Modifier.padding(horizontalInsets),
            )

            Surface(
                modifier = Modifier.fillMaxWidth().padding(horizontalInsets),
                color = if (fraction < 1f) expandedContainerColor else collapsedContainerColor
            ) {
                val currentHeight = collapsedHeight * fraction + expandedHeight * (1f - fraction)

                Box(
                    modifier = Modifier.height(currentHeight)
                ) {
                    headerContent(fraction)
                }
            }
        },
        content = { innerPadding ->
            content(innerPadding)
        }
    )
}