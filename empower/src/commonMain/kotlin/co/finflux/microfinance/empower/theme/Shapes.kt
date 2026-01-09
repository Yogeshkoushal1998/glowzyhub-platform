package co.finflux.microfinance.empower.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class Shapes(
    val default: Shape = RectangleShape,
    val small: Shape = RoundedCornerShape(4.dp),
    val medium: Shape = RoundedCornerShape(8.dp),
    val large: Shape = RoundedCornerShape(12.dp),
    val extraLarge: Shape = RoundedCornerShape(16.dp),
    val circle: Shape = CircleShape,
    val bottomSheet: Shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    val card : Shape = RoundedCornerShape(16.dp),
    val button : Shape = RoundedCornerShape(40.dp),
    val badge : Shape = RoundedCornerShape(40.dp),
    val linearProgressIndicator: Shape = RoundedCornerShape(4.dp),
    val bottomCurvedCard: Shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
)

internal val LocalShapes = staticCompositionLocalOf { Shapes() }