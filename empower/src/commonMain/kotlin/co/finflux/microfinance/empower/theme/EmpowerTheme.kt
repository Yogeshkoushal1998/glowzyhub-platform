package co.finflux.microfinance.empower.theme

import EmpoweredRippleTheme
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

object EmpowerTheme {
    val colors: Colors
        @Composable
        @ReadOnlyComposable
        get() = LocalColors.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val shapes: Shapes
        @Composable
        @ReadOnlyComposable
        get() = LocalShapes.current

    val sizes: Sizes
        @Composable
        @ReadOnlyComposable
        get() = LocalSizes.current
}

@Composable
fun EmpowerTheme(
    colors: Colors = EmpowerTheme.colors,
    typography: Typography = EmpowerTheme.typography,
    shapes: Shapes = EmpowerTheme.shapes,
    sizes: Sizes = EmpowerTheme.sizes,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalColors provides colors,
        LocalTypography provides typography,
        LocalShapes provides shapes,
        LocalSizes provides sizes,
        LocalRippleTheme provides EmpoweredRippleTheme
        /*LocalViewConfiguration provides LBViewConfiguration(
            ViewConfiguration(
                LocalContext.current
            )
        )*/
    ) {
        content()
    }
}
