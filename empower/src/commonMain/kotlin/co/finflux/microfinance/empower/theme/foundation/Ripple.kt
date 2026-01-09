package co.finflux.microfinance.empower.theme.foundation

import androidx.compose.foundation.Indication
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun rememberRipple(
    bounded: Boolean = true,
    radius: Dp = Dp.Unspecified,
    color: Color = Color.Unspecified
): Indication {
    return androidx.compose.material.ripple.rememberRipple(
        bounded = bounded,
        radius = radius,
        color = color
    )
}