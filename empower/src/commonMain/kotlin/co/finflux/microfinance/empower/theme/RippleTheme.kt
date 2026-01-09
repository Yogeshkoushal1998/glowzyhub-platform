import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple.RippleTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Immutable
internal object EmpoweredRippleTheme : RippleTheme {
    @Composable
    override fun defaultColor() = EmpowerTheme.colors.primary.c50

    @Composable
    override fun rippleAlpha(): RippleAlpha = DefaultRippleAlpha
}

private val DefaultRippleAlpha = RippleAlpha(
    pressedAlpha = StateTokens.PressedStateLayerOpacity,
    focusedAlpha = StateTokens.FocusStateLayerOpacity,
    draggedAlpha = StateTokens.DraggedStateLayerOpacity,
    hoveredAlpha = StateTokens.HoverStateLayerOpacity
)

internal object StateTokens {
    const val DraggedStateLayerOpacity = .7f
    const val FocusStateLayerOpacity = .7f
    const val HoverStateLayerOpacity = .7f
    const val PressedStateLayerOpacity = .7f
}