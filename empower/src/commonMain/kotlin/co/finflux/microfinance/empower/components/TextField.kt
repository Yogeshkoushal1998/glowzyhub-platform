package co.finflux.microfinance.empower.components
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.components.field.FieldContent
import co.finflux.microfinance.empower.components.field.FieldLabel
import co.finflux.microfinance.empower.components.field.FieldMessage
import co.finflux.microfinance.empower.components.field.ValidationErrorField
import co.finflux.microfinance.empower.theme.EmpowerTheme
import co.finflux.microfinance.empower.theme.LocalColors
import co.finflux.microfinance.empower.theme.LocalShapes
import co.finflux.microfinance.empower.theme.LocalTypography
import co.finflux.microfinance.empower.common.ui.ValidationError

@Suppress("CyclomaticComplexMethod", "MaxLineLength")
@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    optional: Boolean = false,
    label: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    error: @Composable (() -> Unit)? = null,
    info: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    onLeadingIconClick: (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    maxLength: Int? = null,
    formKey: String? = null,
    validationError: Map<String, ValidationError>? = null,
    onValidationError: @Composable ((String) -> Unit)? = null,
) {
    val shape = LocalShapes.current.medium
    Column {
        CompositionLocalProvider(
            LocalTextStyle provides LocalTypography.current.bodyB2
        ) {
            var textFieldValueState by remember { mutableStateOf(TextFieldValue(text = value)) }
            val textFieldValue = textFieldValueState.copy(text = value)
            if (label != null) {
                FieldLabel(optional, label)
                gapH8
            }
            val isFocused = interactionSource.collectIsFocusedAsState().value
            val inputState: InputState = when (isFocused) {
                true -> when (error != null) {
                    true -> InputState.FocusedError
                    false -> InputState.Focused
                }
                false -> when (error != null) {
                    true -> InputState.NormalError
                    false -> InputState.Normal
                }
            }
            // If color is not provided via the text style, use content color as a default
            val textStyle = LocalTextStyle.current
            val mergedTextStyle =
                textStyle.copy(color = LocalColors.current.secondary.c900)
            val transition = updateTransition(inputState, "stateTransition")
            val borderColor = transition.animateColor(
                transitionSpec = { tween(durationMillis = AnimationDuration) },
                label = "borderColor"
            ) {
                if (enabled.not()) {
                    LocalColors.current.neutral.c200
                }
                else {
                    when (it) {
                        InputState.Normal -> Color.Transparent
                        InputState.Focused -> LocalColors.current.primary.c900
                        InputState.NormalError, InputState.FocusedError ->
                            LocalColors.current.error.c900
                    }
                }
            }
            val backgroundColor = when {
                enabled -> LocalColors.current.shades.white
                else -> LocalColors.current.neutral.c100
            }
            val brushColor = transition.animateColor(
                transitionSpec = { tween(durationMillis = AnimationDuration) },
                label = "brushColor"
            ) {
                if (error != null) {
                    LocalColors.current.error.c900
                }
                else {
                    LocalColors.current.primary.c900
                }
            }
            BasicTextField(
                value = textFieldValue,
                onValueChange = {
                    if (maxLength == null || it.text.length <= maxLength){
                        textFieldValueState = it
                        if (value != it.text) {
                            onValueChange(it.text)
                        }
                    }
                },
                modifier = modifier
                    .border(1.dp, borderColor.value, shape)
                    .background(color = backgroundColor, shape = shape)
                    .defaultMinSize(
                        minWidth = TextFieldDefaults.MinWidth,
                        minHeight = 53.dp
                    ),
                enabled = enabled,
                readOnly = readOnly,
                textStyle = mergedTextStyle,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                singleLine = singleLine,
                maxLines = maxLines,
                visualTransformation = visualTransformation,
                interactionSource = interactionSource,
                cursorBrush = SolidColor(brushColor.value),
                decorationBox = { innerTextField ->
                    Column(modifier = Modifier.padding(start = EmpowerTheme.sizes.p16, top = EmpowerTheme.sizes.p8)) {
                        if (title != null) {
                            Box(modifier = Modifier.padding(start = EmpowerTheme.sizes.p0)) {
                                title()
                            }
                        }
                        Box(
                            modifier = Modifier.padding(start = EmpowerTheme.sizes.p0)
                        ) {
                            FieldContent(
                                fieldContent = innerTextField,
                                placeholder = when (textFieldValue.text.isEmpty()) {
                                    true -> placeholder
                                    false -> null
                                },
                                leadingIcon = leadingIcon,
                                onLeadingIconClick = onLeadingIconClick,
                                trailingIcon = trailingIcon,
                                onTrailingIconClick = onTrailingIconClick,
                                singleLine = singleLine,
                                contentFieldPadding =  if (title != null) EmpowerTheme.sizes.p0 else EmpowerTheme.sizes.p12
                            )
                        }
                    }
                }
            )
            ValidationErrorField(
                formKey = formKey,
                validatorError = validationError,
                onValidationError = onValidationError,
            )
            FieldMessage(
                error = error,
                info = if (isFocused) info else null, // Present info only in focused mode.
            )
        }
    }
}
private enum class InputState {
    Normal,
    NormalError,
    Focused,
    FocusedError,
}
private const val AnimationDuration = 150
