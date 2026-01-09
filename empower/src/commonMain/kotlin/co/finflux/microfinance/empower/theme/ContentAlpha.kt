package co.finflux.microfinance.empower.theme


import androidx.compose.material3.ColorScheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.luminance

object ContentAlpha {

    val high: Float
        @Composable
        get() = alpha(
            highContrastAlpha = HighContrastContentAlpha.HIGH,
            lowContrastAlpha = LowContrastContentAlpha.HIGH
        )

    val medium: Float
        @Composable
        get() = alpha(
            highContrastAlpha = HighContrastContentAlpha.MEDIUM,
            lowContrastAlpha = LowContrastContentAlpha.MEDIUM
        )

    val disabled: Float
        @Composable
        get() = alpha(
            highContrastAlpha = HighContrastContentAlpha.DISABLED,
            lowContrastAlpha = LowContrastContentAlpha.DISABLED
        )

    @Composable
    private fun alpha(
        /*@FloatRange(from = 0.0, to = 1.0)*/
        highContrastAlpha: Float,
        /*@FloatRange(from = 0.0, to = 1.0)*/
        lowContrastAlpha: Float,
    ): Float {
        val contentColor = LocalContentColor.current
        val lightTheme = MaterialTheme.colorScheme.isLight()
        return if (lightTheme) {
            if (contentColor.luminance() > 0.5) highContrastAlpha else lowContrastAlpha
        } else {
            if (contentColor.luminance() < 0.5) highContrastAlpha else lowContrastAlpha
        }
    }
}


private object HighContrastContentAlpha {
    const val HIGH: Float = 1.00f
    const val MEDIUM: Float = 0.74f
    const val DISABLED: Float = 0.50f
}

private object LowContrastContentAlpha {
    const val HIGH: Float = 0.87f
    const val MEDIUM: Float = 0.60f
    const val DISABLED: Float = 0.50f
}

@Composable
fun ColorScheme.isLight() = this.background.luminance() > 0.5