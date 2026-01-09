package co.finflux.microfinance.empower.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
class Sizes(
    val p0: Dp = 0.dp,
    val p1: Dp = 1.dp,
    val p2: Dp = 2.dp,
    val p4: Dp = 4.dp,
    val p8: Dp = 8.dp,
    val p10: Dp = 10.dp,
    val p12: Dp = 12.dp,
    val p16: Dp = 16.dp,
    val p20: Dp = 20.dp,
    val p24: Dp = 24.dp,
    val p32: Dp = 32.dp,
    val p40: Dp = 40.dp,
    val p42: Dp = 42.dp,
    val p48: Dp = 48.dp,
    val p56: Dp = 56.dp,
    val p67: Dp = 67.dp,
    val p72: Dp = 72.dp,
    val p80: Dp = 80.dp,
    val p112: Dp = 112.dp,
    val p133: Dp = 133.dp,
    val p142: Dp = 142.dp,
    val p246: Dp = 246.dp,
)

internal val LocalSizes = staticCompositionLocalOf { Sizes() }
