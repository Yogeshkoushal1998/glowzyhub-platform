package co.finflux.microfinance.empower.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.theme.EmpowerTheme
import co.finflux.microfinance.empower.theme.LocalShapes

@Composable
fun Badge(
    modifier: Modifier = Modifier,
    colors: BadgeColors = BadgeDefaults.badgeColors(),
    content: @Composable () -> Unit,
) {
    val backgroundColor = colors.backgroundColor()
    val contentColor = colors.contentColor()
    CompositionLocalProvider(
        LocalTextStyle provides EmpowerTheme.typography.footerSemiBoldCaps,
        LocalContentColor provides contentColor
    ) {
        Box(
            modifier = modifier
                .background(color = backgroundColor, shape = LocalShapes.current.badge)
                .border(
                    width = 1.dp,
                    color = colors.borderColor(),
                    shape = LocalShapes.current.badge
                )
                .padding(horizontal = EmpowerTheme.sizes.p8, vertical = EmpowerTheme.sizes.p4)
                .semantics(mergeDescendants = false) {}
                .pointerInput(Unit) {},
            propagateMinConstraints = true
        ) {
            content()
        }
    }
}

object BadgeDefaults {
    @Composable
    fun badgeColors(
        backgroundColor: Color = EmpowerTheme.colors.secondary.c50,
        contentColor: Color = EmpowerTheme.colors.secondary.c900,
        borderColor: Color = EmpowerTheme.colors.secondary.c100
    ): BadgeColors {
        return DefaultBadgeColors(
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            borderColor = borderColor
        )
    }

    @Composable
    fun successBadgeColors(
        backgroundColor: Color = EmpowerTheme.colors.success.c50,
        contentColor: Color = EmpowerTheme.colors.success.c900,
        borderColor: Color = EmpowerTheme.colors.success.c100
    ): BadgeColors {
        return DefaultBadgeColors(
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            borderColor = borderColor
        )
    }

    @Composable
    fun warningBadgeColors(
        backgroundColor: Color = EmpowerTheme.colors.warning.c50,
        contentColor: Color = EmpowerTheme.colors.warning.c900,
        borderColor: Color = EmpowerTheme.colors.warning.c100
    ): BadgeColors {
        return DefaultBadgeColors(
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            borderColor = borderColor
        )
    }

    @Composable
    fun errorBadgeColors(
        backgroundColor: Color = EmpowerTheme.colors.error.c50,
        contentColor: Color = EmpowerTheme.colors.error.c900,
        borderColor: Color = EmpowerTheme.colors.error.c100
    ): BadgeColors {
        return DefaultBadgeColors(
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            borderColor = borderColor
        )
    }

    @Composable
    fun themeBadgeColors(
        backgroundColor: Color = EmpowerTheme.colors.primary.c50,
        contentColor: Color = EmpowerTheme.colors.primary.c900,
        borderColor: Color = EmpowerTheme.colors.primary.c100
    ): BadgeColors {
        return DefaultBadgeColors(
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            borderColor = borderColor
        )
    }
}

@Stable
interface BadgeColors {
    @Composable
    fun backgroundColor(): Color

    @Composable
    fun contentColor(): Color

    @Composable
    fun borderColor(): Color
}

@Immutable
private class DefaultBadgeColors(
    private val backgroundColor: Color,
    private val contentColor: Color,
    private val borderColor: Color
) : BadgeColors {
    @Composable
    override fun backgroundColor(): Color {
        return backgroundColor
    }

    @Composable
    override fun contentColor(): Color {
        return contentColor
    }

    @Composable
    override fun borderColor(): Color {
        return borderColor
    }

}