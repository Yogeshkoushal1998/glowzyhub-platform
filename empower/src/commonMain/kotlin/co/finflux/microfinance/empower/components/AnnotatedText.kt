package co.finflux.microfinance.empower.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import co.finflux.microfinance.empower.theme.EmpowerTheme
import kotlinx.datetime.Clock

@Composable
fun AnnotatedText(
    text: String,
    linkTexts: List<String>,
    onLinkClick: (String) -> Unit,
    linkTextColor: Color = EmpowerTheme.colors.primary.c900
) {
    val annotatedText = remember {
        buildAnnotatedString {
            var start = 0
            linkTexts.forEach { linkText ->
                val startIndex = text.indexOf(linkText, start)
                if (startIndex != -1) {
                    append(text.substring(start, startIndex))
                    pushStringAnnotation(tag = "CLICKABLE_LINK", annotation = linkText)
                    withStyle(style = SpanStyle(color = linkTextColor)) {
                        append(linkText)
                    }
                    pop()
                    start = startIndex + linkText.length
                }
            }
            append(text.substring(start))
        }
    }

    // Store the last click time
    var lastClickTime by remember { mutableStateOf(0L) }
    val debounceTime = remember { 300L }

    ClickableText(
        text = annotatedText,
        style = EmpowerTheme.typography.captionRegular,
        onClick = { offset ->
            val currentTime = Clock.System.now().toEpochMilliseconds()
            // Only proceed if debounceTime has passed
            if (currentTime - lastClickTime >= debounceTime) {
                lastClickTime = currentTime
                annotatedText.getStringAnnotations(
                    tag = "CLICKABLE_LINK",
                    start = offset,
                    end = offset
                ).firstOrNull()?.let { annotation ->
                        onLinkClick(annotation.item)
                    }
            }
        }
    )
}