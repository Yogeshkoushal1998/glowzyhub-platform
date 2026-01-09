package co.finflux.microfinance.empower.components.field

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.with
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.theme.LocalColors
import co.finflux.microfinance.empower.theme.LocalTypography

@OptIn(ExperimentalAnimationApi::class)
@Composable
internal fun FieldMessage(
    error: @Composable (() -> Unit)? = null,
    info: @Composable (() -> Unit)? = null,
) {
    val state = when {
        error != null -> Message.Error(error)
        info != null -> Message.Info(info)
        else -> null
    }
    val color = when (state) {
        is Message.Error -> LocalColors.current.error.c900
        else -> LocalColors.current.primary.c900
    }
    AnimatedContent(
        targetState = state,
        transitionSpec = {
            if (targetState == null || initialState == null) {
                val enter = slideInVertically(animationSpec = tween(AnimationDuration)) +
                        fadeIn(animationSpec = tween(AnimationDuration))
                val exit = slideOutVertically(animationSpec = tween(AnimationDuration)) +
                        fadeOut(animationSpec = tween(AnimationDuration))
                val size = SizeTransform(clip = false) { _, _ -> tween(AnimationDuration) }
                enter with exit using size
            } else {
                val enter = fadeIn(animationSpec = tween(AnimationDuration))
                val exit = fadeOut(animationSpec = tween(AnimationDuration))
                val size = SizeTransform(clip = false) { _, _ -> tween(AnimationDuration) }
                enter with exit using size
            }
        },
    ) { message ->
        if (message != null) {
            Row(Modifier.padding(top = 8.dp)) {
                CompositionLocalProvider(
                    LocalTextStyle provides LocalTypography.current.captionRegular,
                    LocalContentColor provides color,
                ) {
                    message.content.invoke()
                }
            }
        } else {
            // Workaround to prevent shrinking in case of propagated min constraints to fill width.
            Box {}
        }
    }
}

private sealed class Message(
    open val content: @Composable (() -> Unit),
) {
    data class Error(override val content: @Composable () -> Unit) : Message(content)
    data class Info(override val content: @Composable () -> Unit) : Message(content)
}

internal const val AnimationDuration = 150
