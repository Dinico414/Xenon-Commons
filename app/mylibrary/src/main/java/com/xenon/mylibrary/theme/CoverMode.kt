package com.xenon.mylibrary.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

val LocalCoverMode = staticCompositionLocalOf { false }

@Composable
@ReadOnlyComposable
fun <T> coverValue(normal: T, cover: T): T =
    if (LocalCoverMode.current) cover else normal
