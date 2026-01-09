package co.finflux.microfinance.empower.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle

data class Typography(
    val displayD1: TextStyle = TextStyle.Default,
    val headingH1: TextStyle = TextStyle.Default,
    val headingH2: TextStyle = TextStyle.Default,
    val headingH3: TextStyle = TextStyle.Default,
    val headingH4: TextStyle = TextStyle.Default,
    val headingH5: TextStyle = TextStyle.Default,
    val headingH6: TextStyle = TextStyle.Default,
    val subHeadingS1: TextStyle = TextStyle.Default,
    val subHeadingS2: TextStyle = TextStyle.Default,
    val bodyB1: TextStyle = TextStyle.Default,
    val bodyB2: TextStyle = TextStyle.Default,
    val captionSemiBoldCaps: TextStyle = TextStyle.Default,
    val captionSemiBold: TextStyle = TextStyle.Default,
    val captionRegular: TextStyle = TextStyle.Default,
    val footerSemiBoldCaps: TextStyle = TextStyle.Default,
    val footerSemiBold: TextStyle = TextStyle.Default,
    val footerRegular: TextStyle = TextStyle.Default,
)


internal val LocalTypography = staticCompositionLocalOf { Typography() }
