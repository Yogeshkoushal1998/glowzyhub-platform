package co.finflux.microfinance.empower.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.theme.EmpowerTheme
import co.finflux.microfinance.empower.theme.LocalSizes
import co.finflux.microfinance.empower.theme.foundation.rememberRipple

@Composable
fun RadioButton(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isError: Boolean = false,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val borderWidth = 2.dp
    val borderColor by animateColorAsState(
        targetValue = when {
            !enabled -> EmpowerTheme.colors.neutral.c400
            else -> EmpowerTheme.colors.primary.c900
        },
        animationSpec = tween(durationMillis = RadioAnimationDuration)
    )
    val backgroundColor by animateColorAsState(
        targetValue = when {
            !selected && enabled -> Color.Transparent
            selected && enabled -> EmpowerTheme.colors.primary.c900
            selected && !enabled -> EmpowerTheme.colors.neutral.c400
            else -> Color.Transparent
        },
        animationSpec = tween(durationMillis = RadioAnimationDuration)
    )
    val selectableModifier =
        if (onClick != null) {
            Modifier.selectable(
                selected = selected,
                onClick = onClick,
                enabled = enabled,
                role = Role.RadioButton,
                interactionSource = interactionSource,
                indication = rememberRipple(
                    bounded = false,
                    radius = RadioRippleRadius
                )
            )
        } else {
            Modifier
        }

    val errorAlpha by animateFloatAsState(
        targetValue = if (isError && enabled) 1f else 0f,
        animationSpec = tween(durationMillis = RadioAnimationDuration)
    )
    val errorStrokeColor = EmpowerTheme.colors.error.c900

    Canvas(
        modifier
            .then(selectableModifier)
            .requiredSize(RadioSize)
    ) {
        if (isError && enabled) {
            drawError(borderWidth, errorStrokeColor, errorAlpha)
        }
        else {
            drawRadio(borderWidth, borderColor, backgroundColor)
        }

    }
}

private fun DrawScope.drawRadio(borderWidth: Dp, borderColor: Color, backgroundColor: Color) {
    val borderWidthPx = borderWidth.toPx()
    drawCircle(
        color = backgroundColor,
        radius = RadioRadiusSize.toPx() - 4.dp.toPx(),
        style = Fill
    )
    drawCircle(
        color = borderColor,
        radius = RadioRadiusSize.toPx() - borderWidthPx / 2,
        style = Stroke(borderWidthPx)
    )
}

private fun DrawScope.drawError(borderWidth: Dp, errorColor: Color, alpha: Float) {
    if (alpha == 0f) return
    val borderWidthPx = borderWidth.toPx()
    drawCircle(
        color = errorColor,
        radius = RadioRadiusSize.toPx() - borderWidthPx / 2,
        style = Stroke(borderWidthPx)
    )
}

@Composable
fun RadioField(
    modifier: Modifier = Modifier,
    selected: Boolean,
    onClick: (() -> Unit)?,
    enabled: Boolean = true,
    isError: Boolean = false,
    labelPosition: RadioLabelPosition = RadioLabelPosition.Left,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(LocalSizes.current.p12),
    contentPadding: PaddingValues = PaddingValues(),
    label: @Composable ColumnScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }

    val selectable = if (onClick != null) {
        Modifier
            .selectable(
                selected = selected,
                onClick = onClick,
                enabled = enabled,
                role = Role.RadioButton,
                interactionSource = interactionSource,
                indication = null,
            )
    } else {
        Modifier
    }
    Row(
        modifier = modifier
            .then(selectable)
            .padding(contentPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = horizontalArrangement,
    ) {
        val radioVerticalShift = 2.dp
        //Show Only Radio according to label position
        if (labelPosition == RadioLabelPosition.Left) {
            RadioButton(
                modifier = Modifier.padding(top = radioVerticalShift),
                selected = selected,
                onClick = onClick,
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
            )
        }
        Column {
            CompositionLocalProvider(
                LocalTextStyle provides EmpowerTheme.typography.subHeadingS2,
                LocalContentColor provides EmpowerTheme.colors.secondary.c900,
            ) {
                label()
            }
        }
        //Show Only Radio according to label position
        if (labelPosition == RadioLabelPosition.Right) {
            RadioButton(
                modifier = Modifier.padding(top = radioVerticalShift),
                selected = selected,
                onClick = onClick,
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
            )
        }
    }
}

enum class RadioLabelPosition {
    Left,
    Right
}

private const val RadioAnimationDuration = 100

private val RadioSize = 20.dp
private val RadioRadiusSize = RadioSize / 2
private val RadioRippleRadius = 16.dp
private val ErrorShadowSize = 24.dp
@Suppress("UnusedPrivateProperty")
private val ErrorShadowRadius = ErrorShadowSize / 2