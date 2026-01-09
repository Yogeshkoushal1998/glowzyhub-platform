package co.finflux.microfinance.empower.theme

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

// Blue Palette
internal val Blue50 = Color(0xFFE9F4FE)
internal val Blue100 = Color(0xFFD3EAFD)
internal val Blue200 = Color(0xFFBCDFFB)
internal val Blue300 = Color(0xFFA6D5FA)
internal val Blue400 = Color(0xFF90CAF9)
internal val Blue500 = Color(0xFF7AC0F8)
internal val Blue600 = Color(0xFF64B6F7)
internal val Blue700 = Color(0xFF4DABF5)
internal val Blue800 = Color(0xFF37A0F4)
internal val Blue900 = Color(0xFF2196F3)

// Dark Blue Palette
internal val DarkBlue50 = Color(0xFFE5EBF0)
internal val DarkBlue100 = Color(0xFFCCD6E0)
internal val DarkBlue200 = Color(0xFFB2C2D1)
internal val DarkBlue300 = Color(0xFF99ADC2)
internal val DarkBlue400 = Color(0xFF8099B2)
internal val DarkBlue500 = Color(0xFF6684A3)
internal val DarkBlue600 = Color(0xFF4C7094)
internal val DarkBlue700 = Color(0xFF335C84)
internal val DarkBlue800 = Color(0xFF194775)
internal val DarkBlue900 = Color(0xFF003366)

// Grey Palette
internal val Grey50 = Color(0xFFF5F6F7)
internal val Grey100 = Color(0xFFECEEF0)
internal val Grey200 = Color(0xFFE2E5E8)
internal val Grey300 = Color(0xFFD8DCE0)
internal val Grey400 = Color(0xFFCED3D9)
internal val Grey500 = Color(0xFFC5CBD1)
internal val Grey600 = Color(0xFFBBC2CA)
internal val Grey700 = Color(0xFFB1B9C2)
internal val Grey800 = Color(0xFFA8B1BB)
internal val Grey900 = Color(0xFF9EA8B3)

// Green Palette
internal val Green50 = Color(0xFFE8F5E5)
internal val Green100 = Color(0xFFD1ECCC)
internal val Green200 = Color(0xFFBAE2B2)
internal val Green300 = Color(0xFFA3D999)
internal val Green400 = Color(0xFF8CCF80)
internal val Green500 = Color(0xFF75C666)
internal val Green600 = Color(0xFF5FBC4C)
internal val Green700 = Color(0xFF48B233)
internal val Green800 = Color(0xFF31A919)
internal val Green900 = Color(0xFF1A9F00)

// Yellow Palette
internal val Yellow50 = Color(0xFFFEF6EC)
internal val Yellow100 = Color(0xFFFDECDA)
internal val Yellow200 = Color(0xFFFCE3C7)
internal val Yellow300 = Color(0xFFFBDAB5)
internal val Yellow400 = Color(0xFFFAD1A3)
internal val Yellow500 = Color(0xFFF9C790)
internal val Yellow600 = Color(0xFFF8BE7E)
internal val Yellow700 = Color(0xFFF6B56B)
internal val Yellow800 = Color(0xFFF5AC59)
internal val Yellow900 = Color(0xFFF4A246)

// Red Palette
internal val Red50 = Color(0xFFF9EBEB)
internal val Red100 = Color(0xFFF3D6D6)
internal val Red200 = Color(0xFFEEC2C2)
internal val Red300 = Color(0xFFE8AEAE)
internal val Red400 = Color(0xFFE29999)
internal val Red500 = Color(0xFFDC8585)
internal val Red600 = Color(0xFFD67171)
internal val Red700 = Color(0xFFD15D5D)
internal val Red800 = Color(0xFFCB4848)
internal val Red900 = Color(0xFFC53434)

// Black and White
internal val Black = Color(0xFF000000)
internal val White = Color(0xFFFFFFFF)

internal val shadowColor = Color(0XFFD4D7DA) //todo get the right color
data class Primary(
    val c50: Color = Blue50,
    val c100: Color = Blue100,
    val c200: Color = Blue200,
    val c300: Color = Blue300,
    val c400: Color = Blue400,
    val c500: Color = Blue500,
    val c600: Color = Blue600,
    val c700: Color = Blue700,
    val c800: Color = Blue800,
    val c900: Color = Blue900
)

data class Secondary(
    val c50: Color = DarkBlue50,
    val c100: Color = DarkBlue100,
    val c200: Color = DarkBlue200,
    val c300: Color = DarkBlue300,
    val c400: Color = DarkBlue400,
    val c500: Color = DarkBlue500,
    val c600: Color = DarkBlue600,
    val c700: Color = DarkBlue700,
    val c800: Color = DarkBlue800,
    val c900: Color = DarkBlue900
)

data class Neutral(
    val c50: Color = Grey50,
    val c100: Color = Grey100,
    val c200: Color = Grey200,
    val c300: Color = Grey300,
    val c400: Color = Grey400,
    val c500: Color = Grey500,
    val c600: Color = Grey600,
    val c700: Color = Grey700,
    val c800: Color = Grey800,
    val c900: Color = Grey900
)

data class Success(
    val c50: Color = Green50,
    val c100: Color = Green100,
    val c200: Color = Green200,
    val c300: Color = Green300,
    val c400: Color = Green400,
    val c500: Color = Green500,
    val c600: Color = Green600,
    val c700: Color = Green700,
    val c800: Color = Green800,
    val c900: Color = Green900
)

data class Warning(
    val c50: Color = Yellow50,
    val c100: Color = Yellow100,
    val c200: Color = Yellow200,
    val c300: Color = Yellow300,
    val c400: Color = Yellow400,
    val c500: Color = Yellow500,
    val c600: Color = Yellow600,
    val c700: Color = Yellow700,
    val c800: Color = Yellow800,
    val c900: Color = Yellow900
)

data class Error(
    val c50: Color = Red50,
    val c100: Color = Red100,
    val c200: Color = Red200,
    val c300: Color = Red300,
    val c400: Color = Red400,
    val c500: Color = Red500,
    val c600: Color = Red600,
    val c700: Color = Red700,
    val c800: Color = Red800,
    val c900: Color = Red900
)

data class Shades(
    val white: Color = White,
    val black: Color = Black,
)

data class Colors(
    val primary: Primary,
    val secondary: Secondary,
    val neutral: Neutral,
    val success: Success,
    val warning: Warning,
    val error: Error,
    val shades: Shades,
)

private val LightColorPalette = Colors(
    primary = Primary(),
    secondary = Secondary(),
    neutral = Neutral(),
    success = Success(),
    warning = Warning(),
    error = Error(),
    shades = Shades()
)

internal val LocalColors: ProvidableCompositionLocal<Colors> =
    compositionLocalOf { LightColorPalette }

