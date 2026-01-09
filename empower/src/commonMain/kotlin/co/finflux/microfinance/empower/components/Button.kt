package co.finflux.microfinance.empower.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.theme.LocalColors
import co.finflux.microfinance.empower.theme.LocalShapes
import co.finflux.microfinance.empower.theme.LocalSizes
import co.finflux.microfinance.empower.theme.LocalTypography
import co.finflux.microfinance.empower.theme.foundation.debouncedClickable
import co.finflux.microfinance.empower.theme.foundation.rememberRipple
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.primaryButtonColors(),
    text: String,
    prefixIcon: DrawableResource? = null,
    suffixIcon: DrawableResource? = null,
) {
    ButtonContent(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        colors = colors,
        text = text,
        prefixIcon = prefixIcon,
        suffixIcon = suffixIcon
    )
}

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SecondaryButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.secondaryButtonColors(),
    text: String,
    prefixIcon: DrawableResource? = null,
    suffixIcon: DrawableResource? = null,
) {
    ButtonContent(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        colors = colors,
        text = text,
        prefixIcon = prefixIcon,
        suffixIcon = suffixIcon
    )
}


@OptIn(ExperimentalResourceApi::class)
@Composable
fun TertiaryButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.tertiaryButtonColors(),
    text: String,
    prefixIcon: DrawableResource? = null,
    suffixIcon: DrawableResource? = null,
) {
    ButtonContent(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        colors = colors,
        text = text,
        prefixIcon = prefixIcon,
        suffixIcon = suffixIcon
    )
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun ButtonContent(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    colors: ButtonColors,
    text: String,
    prefixIcon: DrawableResource? = null,
    suffixIcon: DrawableResource? = null,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = colors,
        modifier = modifier
    ) {
        if (prefixIcon != null) {
            Icon(
                painter = painterResource(resource = prefixIcon),
                contentDescription = null,
            )
            gapW8
        }
        Text(
            text = text
        )
        if (suffixIcon != null) {
            gapW8
            Icon(
                painter = painterResource(resource = suffixIcon),
                contentDescription = null
            )
        }
    }
}

@Composable
fun Button(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    content: @Composable RowScope.() -> Unit,
) {
    val contentColor by colors.contentColor(enabled = enabled)
    val borderStroke = colors.borderColor(enabled = enabled).value.let {
        if (it != Color.Transparent) {
            BorderStroke(
                width = BorderWidth,
                color = it
            )
        } else {
            null
        }
    }
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(
                color = colors.backgroundColor(enabled = enabled).value,
                shape = LocalShapes.current.button
            )
            .then(
                if (borderStroke != null) {
                    Modifier.border(
                        border = borderStroke,
                        shape = LocalShapes.current.button
                    )
                } else {
                    Modifier
                }
            )
            .clip(LocalShapes.current.button)
            .debouncedClickable(
                indication = rememberRipple(color = colors.rippleColor()),
                interactionSource = interactionSource,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick
            )
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalTextStyle provides LocalTypography.current.headingH6
        ) {
            Row(
                modifier = Modifier.padding(
                    vertical = LocalSizes.current.p12,
                    horizontal = LocalSizes.current.p16
                ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }
    }
}

@Stable
interface ButtonColors {
    @Composable
    fun backgroundColor(enabled: Boolean): State<Color>

    @Composable
    fun contentColor(enabled: Boolean): State<Color>

    @Composable
    fun borderColor(enabled: Boolean): State<Color>

    @Composable
    fun rippleColor(): Color
}

object ButtonDefaults {

    @Composable
    fun buttonColors(
        backgroundColor: Color = LocalColors.current.primary.c900,
        contentColor: Color = LocalColors.current.shades.white,
        disabledBackgroundColor: Color = LocalColors.current.neutral.c100,
        disabledContentColor: Color = LocalColors.current.neutral.c500,
        borderColor: Color = Color.Transparent,
        disabledBorderColor: Color = Color.Transparent,
        rippleColor: Color = LocalColors.current.primary.c700
    ): ButtonColors = DefaultButtonColors(
        backgroundColor = backgroundColor,
        contentColor = contentColor,
        disabledBackgroundColor = disabledBackgroundColor,
        disabledContentColor = disabledContentColor,
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
        rippleColor = rippleColor,
    )

    @Composable
    fun primaryButtonColors(): ButtonColors = DefaultButtonColors(
        backgroundColor = LocalColors.current.primary.c900,
        contentColor = LocalColors.current.shades.white,
        disabledBackgroundColor = LocalColors.current.neutral.c100,
        disabledContentColor = LocalColors.current.neutral.c500,
        borderColor = Color.Transparent,
        disabledBorderColor = Color.Transparent,
        rippleColor = LocalColors.current.primary.c700
    )

    @Composable
    fun secondaryButtonColors(): ButtonColors = DefaultButtonColors(
        backgroundColor = LocalColors.current.shades.white,
        contentColor = LocalColors.current.primary.c900,
        disabledBackgroundColor = Color.Transparent,
        disabledContentColor = LocalColors.current.neutral.c400,
        borderColor = LocalColors.current.primary.c900,
        disabledBorderColor = LocalColors.current.neutral.c200,
        rippleColor = LocalColors.current.primary.c50
    )

    @Composable
    fun tertiaryButtonColors(): ButtonColors = DefaultButtonColors(
        backgroundColor = Color.Transparent,
        contentColor = LocalColors.current.primary.c900,
        disabledBackgroundColor = Color.Transparent,
        disabledContentColor = LocalColors.current.neutral.c400,
        borderColor = Color.Transparent,
        disabledBorderColor = Color.Transparent,
        rippleColor = LocalColors.current.primary.c50
    )
}

@Suppress("LongParameterList")
@Immutable
private class DefaultButtonColors(
    private val backgroundColor: Color,
    private val contentColor: Color,
    private val disabledBackgroundColor: Color,
    private val disabledContentColor: Color,
    private val borderColor: Color,
    private val disabledBorderColor: Color,
    private val rippleColor : Color
) : ButtonColors {
    @Composable
    override fun backgroundColor(enabled: Boolean): State<Color> {
        return rememberUpdatedState(if (enabled) backgroundColor else disabledBackgroundColor)
    }

    @Composable
    override fun contentColor(enabled: Boolean): State<Color> {
        return rememberUpdatedState(if (enabled) contentColor else disabledContentColor)
    }

    @Composable
    override fun borderColor(enabled: Boolean): State<Color> {
        return rememberUpdatedState(if (enabled) borderColor else disabledBorderColor)
    }

    @Composable
    override fun rippleColor(): Color {
        return rippleColor
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as DefaultButtonColors

        if (backgroundColor != other.backgroundColor) return false
        if (contentColor != other.contentColor) return false
        if (disabledBackgroundColor != other.disabledBackgroundColor) return false
        if (disabledContentColor != other.disabledContentColor) return false

        return true
    }

    override fun hashCode(): Int {
        var result = backgroundColor.hashCode()
        result = 31 * result + contentColor.hashCode()
        result = 31 * result + disabledBackgroundColor.hashCode()
        result = 31 * result + disabledContentColor.hashCode()
        return result
    }
}

private val BorderWidth = 2.dp

