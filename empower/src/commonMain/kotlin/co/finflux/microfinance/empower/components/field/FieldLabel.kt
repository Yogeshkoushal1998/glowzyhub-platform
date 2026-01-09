package co.finflux.microfinance.empower.components.field

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import co.finflux.microfinance.empower.theme.LocalTypography

@Suppress("UnusedParameter")
@Composable
internal fun FieldLabel(
    optional: Boolean = false,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalTextStyle provides LocalTypography.current.captionRegular
    ) {
        Row {
            content()
            /*if (optional) {
                Text(
                    text = " ${stringResource(id = R.string.optional_label)}",
                    style = LocalTypography.current.normal75,
                    color = LocalColors.current.contentColors.secondaryText
                )
            }*/
        }
    }
}
