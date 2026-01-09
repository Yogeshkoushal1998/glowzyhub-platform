
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.components.Text
import co.finflux.microfinance.empower.components.field.ValidationErrorField
import co.finflux.microfinance.empower.components.gapH4
import co.finflux.microfinance.empower.theme.EmpowerTheme
import co.finflux.microfinance.empower.theme.LocalColors
import co.finflux.microfinance.empower.common.ui.ValidationError

@Composable
fun OtpView(
    otpText: String,
    modifier: Modifier = Modifier,
    charColor: Color = EmpowerTheme.colors.shades.black,
    containerColor: Color = EmpowerTheme.colors.shades.white,
    selectedContainerColor: Color = EmpowerTheme.colors.shades.white,
    charBackground: Color = EmpowerTheme.colors.shades.white,
    charStyle: TextStyle = EmpowerTheme.typography.headingH6,
    containerSize: Dp = charStyle.fontSize.value.dp * 5,
    containerRadius: Dp = EmpowerTheme.sizes.p8,
    containerSpacing: Dp = EmpowerTheme.sizes.p16,
    otpCount: Int = 4,
    enabled: Boolean = true,
    password: Boolean = false,
    passwordChar: String = "*",
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    onOtpTextChange: (String) -> Unit,
    error: @Composable (() -> Unit)? = null,
    formKey: String? = null,
    validationError: Map<String, ValidationError>? = null,
    onValidationError: @Composable ((String) -> Unit)? = null,
) {
    var selectedContainerColor2 by remember {
        mutableStateOf(
            selectedContainerColor
        )
    }
    BasicTextField(
        modifier = modifier.onFocusChanged {
            selectedContainerColor2 = if (it.isFocused) {
                selectedContainerColor
            } else {
                containerColor
            }
        },
        value = otpText,
        onValueChange = {
            if (it.length <= otpCount) {
                onOtpTextChange.invoke(it)
            }
        },
        enabled = enabled,
        keyboardOptions = keyboardOptions,
        decorationBox = {
            Column {
                Row(horizontalArrangement = Arrangement.spacedBy(containerSpacing)) {
                    repeat(otpCount) { index ->
                        CharView(
                            index = index,
                            otpCount = otpCount,
                            text = otpText,
                            charColor = charColor,
                            containerColor = containerColor,
                            highlightColor = selectedContainerColor2,
                            charStyle = charStyle,
                            containerRadius = containerRadius,
                            containerSize = containerSize,
                            charBackground = charBackground,
                            password = password,
                            passwordChar = passwordChar,
                            error = error?.let { true } ?: false
                        )
                    }
                }
                ValidationErrorField(
                    formKey = formKey,
                    validatorError = validationError,
                    onValidationError = onValidationError,
                )
                gapH4
                Box(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    error?.invoke()
                }
            }
        }
    )
}

@Composable
private fun CharView(
    index: Int,
    otpCount: Int,
    text: String,
    charColor: Color,
    highlightColor: Color,
    containerColor: Color,
    charStyle: TextStyle,
    containerSize: Dp,
    containerRadius: Dp,
    charBackground: Color = Color.Transparent,
    password: Boolean = false,
    passwordChar: String = "*",
    error: Boolean
) {

    val containerColor2 =
        if (index == text.length || index == otpCount - 1 && text.length == otpCount) highlightColor else containerColor
    val errorBorder = LocalColors.current.error.c900
    val borderColor = if (error) errorBorder else containerColor2
    val modifier =
        Modifier
            .size(containerSize)
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(containerRadius)
            )
            .padding(bottom = 4.dp)
            .clip(RoundedCornerShape(containerRadius))
            .background(charBackground)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        val char = when {
            index >= text.length -> ""
            password -> passwordChar
            else -> text[index].toString()
        }
        Text(
            text = char,
            color = charColor,
            modifier = modifier.wrapContentHeight(),
            style = charStyle,
            textAlign = TextAlign.Center,
        )
    }
}