package co.finflux.microfinance.empower.common.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import co.finflux.microfinance.empower.components.Card
import co.finflux.microfinance.empower.components.Text
import co.finflux.microfinance.empower.components.gapH16
import co.finflux.microfinance.empower.theme.EmpowerTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun CircularIconButton(
    icon: DrawableResource,
    text: String,
    textColor: Color = EmpowerTheme.colors.secondary.c900,
    onClick: () -> Unit = {},
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            contentPadding = PaddingValues(EmpowerTheme.sizes.p8),
            modifier = Modifier.clickable(onClick = onClick),
            shape = EmpowerTheme.shapes.circle,
            elevation = EmpowerTheme.sizes.p2
        ) {
            Image(
                painter = painterResource(icon),
                contentDescription = "Circular Icon Button",
            )
        }
        gapH16
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.width(EmpowerTheme.sizes.p67)
        ) {
            Text(
                text = text,
                color = textColor,
                style = EmpowerTheme.typography.captionSemiBold,
                textAlign = TextAlign.Center,
            )
        }
    }
}