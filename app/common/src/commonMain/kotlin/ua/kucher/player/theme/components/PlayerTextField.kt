
package ua.kucher.player.theme.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.distinctUntilChanged
import org.jetbrains.compose.resources.vectorResource
import player.app.common.generated.resources.Res
import player.app.common.generated.resources.ic_search
import ua.kucher.player.theme.PlayerTheme
import ua.kucher.player.theme.components.items.PlayerMenuIconButton

@Composable
fun PlayerTextField(
    modifier: Modifier = Modifier,
    textValue: String,
    onNewText: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    hint: String = "",
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val state = rememberTextFieldState(
        initialText = textValue
    )

    val interactionSource = remember {
        MutableInteractionSource()
    }

    val currentTextValue = rememberUpdatedState(textValue)
    val currentOnNewText = rememberUpdatedState(onNewText)

    LaunchedEffect(textValue) {
        if (state.text.toString() != textValue) {
            state.setTextAndPlaceCursorAtEnd(textValue)
        }
    }

    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }
            .distinctUntilChanged()
            .collect { newText ->
                if (newText != currentTextValue.value) {
                    currentOnNewText.value(newText)
                }
            }
    }

    val colors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Color.Transparent,
        unfocusedBorderColor = Color.Transparent,
        focusedContainerColor = PlayerTheme.colorScheme.rippleColor,
        unfocusedContainerColor = PlayerTheme.colorScheme.rippleColor,
    )

    val lineLimits = TextFieldLineLimits.SingleLine

    BasicTextField(
        state = state,
        modifier = modifier,
        enabled = true,
        lineLimits = lineLimits,
        cursorBrush = SolidColor(PlayerTheme.colorScheme.primaryTextColor),
        textStyle = PlayerTheme.typography.largeBody.copy(
            color = PlayerTheme.colorScheme.primaryTextColor
        ),
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        interactionSource = interactionSource,
        decorator = OutlinedTextFieldDefaults.decorator(
            state = state,
            enabled = true,
            lineLimits = lineLimits,
            outputTransformation = null,
            interactionSource = interactionSource,
            placeholder = {
                Text(
                    text = hint,
                    style = PlayerTheme.typography.largeBody,
                    color = PlayerTheme.colorScheme.secondaryTextColor,
                )
            },
            leadingIcon = leadingIcon,
            contentPadding = PaddingValues(
                horizontal = PlayerTheme.dimens.dimens12Px,
                vertical = PlayerTheme.dimens.dimens6Px,
            ),
            colors = colors,
            container = {
                OutlinedTextFieldDefaults.Container(
                    enabled = true,
                    isError = false,
                    interactionSource = interactionSource,
                    colors = colors,
                    shape = RoundedCornerShape(
                        PlayerTheme.dimens.dimens16Px
                    ),
                )
            }
        )
    )
}

@Preview
@Composable
private fun PlayerTextFieldPreview() = PlayerTextField(
    textValue = "Never fade away",
    onNewText = {},
    leadingIcon = {
        PlayerMenuIconButton(
            imageVector = vectorResource(Res.drawable.ic_search),
            contentDescription = null,
        )
    }
)
