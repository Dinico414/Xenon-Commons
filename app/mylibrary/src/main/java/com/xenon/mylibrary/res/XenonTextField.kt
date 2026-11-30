package com.xenon.mylibrary.res

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import com.xenon.mylibrary.theme.QuicksandTitleVariable
import com.xenon.mylibrary.values.BigCornerRadius
import com.xenon.mylibrary.values.ExtraBiggerSpacing
import com.xenon.mylibrary.values.LargeMediumPadding
import com.xenon.mylibrary.values.LargestPadding

@Composable
fun XenonTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = LocalTextStyle.current,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = RoundedCornerShape(BigCornerRadius),
    colors: TextFieldColors = xenonTextFieldColors(),
    selectionColor: Color = MaterialTheme.colorScheme.primary,
    forceRequest: Boolean = false,
    mainContextFont: FontFamily = QuicksandTitleVariable,
    subContextFont: FontFamily? = null,
) {
    val state = remember { TextFieldState(value) }

    LaunchedEffect(value) {
        if (state.text.toString() != value) {
            state.setTextAndPlaceCursorAtEnd(value)
        }
    }

    val currentOnValueChange by rememberUpdatedState(onValueChange)
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { text ->
            if (text != value) currentOnValueChange(text)
        }
    }

    @Suppress("NAME_SHADOWING")
    val internalInteractionSource = interactionSource ?: remember { MutableInteractionSource() }

    val isFocused = internalInteractionSource.collectIsFocusedAsState().value

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(forceRequest) {
        if (forceRequest) {
            focusRequester.requestFocus()
        }
    }

    val resolvedTextColor: Color = colors.textColor(
        enabled = enabled,
        isError = isError,
        focused = isFocused
    )
    val finalTextColor: Color = textStyle.color.takeOrElse { resolvedTextColor }
    val effectiveFontFamily = textStyle.fontFamily ?: mainContextFont
    val mergedTextStyle = textStyle.merge(TextStyle(color = finalTextColor, fontFamily = effectiveFontFamily))

    val finalModifier = modifier
        .fillMaxWidth()
        .heightIn(min = ExtraBiggerSpacing)
        .defaultMinSize(
            minWidth = OutlinedTextFieldDefaults.MinWidth,
            minHeight = ExtraBiggerSpacing
        )
        .focusRequester(focusRequester)

    val currentSelectionColors: TextSelectionColors = remember(colors) {
        TextSelectionColors(
            handleColor = selectionColor,
            backgroundColor = selectionColor.copy(alpha = 0.4f)
        )
    }

    val decoratedPlaceholder: @Composable (() -> Unit)? = if (placeholder != null) {
        {
            val placeholderStyle = LocalTextStyle.current
            CompositionLocalProvider(
                LocalTextStyle provides (subContextFont?.let { placeholderStyle.copy(fontFamily = it) } ?: placeholderStyle)
            ) {
                placeholder()
            }
        }
    } else null

    val lineLimits = if (singleLine) {
        TextFieldLineLimits.SingleLine
    } else {
        TextFieldLineLimits.MultiLine(minHeightInLines = minLines, maxHeightInLines = maxLines)
    }

    val keyboardActionHandler = KeyboardActionHandler { performDefaultAction ->
        val imeAction = keyboardOptions.imeAction
        val handled = when (imeAction) {
            androidx.compose.ui.text.input.ImeAction.Done -> keyboardActions.onDone
            androidx.compose.ui.text.input.ImeAction.Go -> keyboardActions.onGo
            androidx.compose.ui.text.input.ImeAction.Next -> keyboardActions.onNext
            androidx.compose.ui.text.input.ImeAction.Previous -> keyboardActions.onPrevious
            androidx.compose.ui.text.input.ImeAction.Search -> keyboardActions.onSearch
            androidx.compose.ui.text.input.ImeAction.Send -> keyboardActions.onSend
            else -> null
        }

        val scope = object : androidx.compose.foundation.text.KeyboardActionScope {
            override fun defaultKeyboardAction(imeAction: androidx.compose.ui.text.input.ImeAction) =
                performDefaultAction()
        }
        if (handled != null) scope.handled() else performDefaultAction()
    }

    CompositionLocalProvider(LocalTextSelectionColors provides currentSelectionColors) {
        OutlinedTextField(
            state = state,
            modifier = finalModifier,
            enabled = enabled,
            readOnly = readOnly,
            textStyle = mergedTextStyle,
            placeholder = decoratedPlaceholder,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            isError = isError,
            keyboardOptions = keyboardOptions,
            onKeyboardAction = keyboardActionHandler,
            lineLimits = lineLimits,
            interactionSource = internalInteractionSource,
            shape = shape,
            colors = colors,
            contentPadding = PaddingValues(horizontal = LargestPadding, vertical = LargeMediumPadding),
        )
    }
}

@Composable
fun xenonTextFieldColors(): TextFieldColors {
    val colorScheme = MaterialTheme.colorScheme
    return OutlinedTextFieldDefaults.colors(
        focusedContainerColor = colorScheme.primary.copy(alpha = 0.25f),
        unfocusedContainerColor = colorScheme.primary.copy(alpha = 0.25f),
        disabledContainerColor = colorScheme.onSurface.copy(alpha = 0.05f),
        errorContainerColor = colorScheme.errorContainer.copy(alpha = 0.25f),
        focusedTextColor = colorScheme.onPrimaryContainer,
        unfocusedTextColor = colorScheme.onPrimaryContainer,
        disabledTextColor = colorScheme.onSurface.copy(alpha = 0.38f),
        errorTextColor = colorScheme.onErrorContainer,
        cursorColor = colorScheme.primary,
        errorCursorColor = colorScheme.error,
        focusedBorderColor = colorScheme.primary,
        unfocusedBorderColor = Color.Transparent,
        disabledBorderColor = colorScheme.onSurface.copy(alpha = 0.12f),
        errorBorderColor = colorScheme.error,
        focusedPlaceholderColor = colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
        unfocusedPlaceholderColor = colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
        disabledPlaceholderColor = colorScheme.onSurface.copy(alpha = 0.38f),
        errorPlaceholderColor = colorScheme.onErrorContainer.copy(alpha = 0.7f),
        selectionColors = TextSelectionColors(
            handleColor = colorScheme.primary,
            backgroundColor = colorScheme.primary.copy(alpha = 0.4f)
        ),
        focusedLeadingIconColor = colorScheme.onSurfaceVariant,
        unfocusedLeadingIconColor = colorScheme.onSurfaceVariant,
        disabledLeadingIconColor = colorScheme.onSurface.copy(alpha = 0.38f),
        errorLeadingIconColor = colorScheme.onErrorContainer,
        focusedTrailingIconColor = colorScheme.onSurfaceVariant,
        unfocusedTrailingIconColor = colorScheme.onSurfaceVariant,
        disabledTrailingIconColor = colorScheme.onSurface.copy(alpha = 0.38f),
        errorTrailingIconColor = colorScheme.onErrorContainer
    )
}
