package co.finflux.microfinance.empower.components

import androidx.compose.foundation.text.ClickableText
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun ClickableText(
    text: AnnotatedString,
    style: TextStyle = EmpowerTheme.typography.captionRegular,
    onClick: (Int) -> Unit
) {
    ClickableText(
        text = text,
        style = style,
        onClick = onClick
    )
}