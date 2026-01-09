package co.finflux.microfinance.empower.common.ui

import Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.microfinance.empower.components.Card
import co.finflux.microfinance.empower.components.Text
import co.finflux.microfinance.empower.components.gapW2
import co.finflux.microfinance.empower.theme.EmpowerTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun IconActionButton (
    leadingIcon: DrawableResource,
    trailingIcon: DrawableResource,
    content: String,
    onClick: () -> Unit = {}
){
    Card (modifier = Modifier
        .padding(EmpowerTheme.sizes.p2),
        shape = EmpowerTheme.shapes.badge,
        contentPadding = PaddingValues(EmpowerTheme.sizes.p8),
        onClick = onClick
    ){
        Row{
            Image(
                painter = painterResource(leadingIcon),
                contentDescription = "languages",
            )
            gapW2
            Text(
                content,
                style = EmpowerTheme.typography.captionSemiBold,
                color = EmpowerTheme.colors.secondary.c900
            )
            gapW2
            Icon(
                painter = painterResource(trailingIcon),
                contentDescription = "chevron_right",
                tint = EmpowerTheme.colors.shades.black,
            )
        }

    }
}