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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.common.ui.ValidationError
import co.finflux.microfinance.empower.theme.LocalColors
import co.finflux.microfinance.empower.theme.LocalTypography

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ValidationErrorField(
    formKey: String? = null,
    validatorError: Map<String, ValidationError>? = null,
    onValidationError: @Composable ((String) -> Unit)? = null,
) {
    val rememberedFormKey = remember {
        formKey
    }

    validatorError?.let { validationErrors ->
        onValidationError?.let {
            AnimatedContent(
                targetState = validationErrors[rememberedFormKey],
                transitionSpec = {
                    if (targetState == null || initialState == null) {
                        val enter = slideInVertically(
                            animationSpec = tween(
                                AnimationDuration
                            )
                        ) +
                                fadeIn(animationSpec = tween(AnimationDuration))
                        val exit = slideOutVertically(
                            animationSpec = tween(
                                AnimationDuration
                            )
                        ) +
                                fadeOut(animationSpec = tween(AnimationDuration))
                        val size = SizeTransform(clip = false) { _, _ ->
                            tween(
                                AnimationDuration
                            )
                        }
                        enter with exit using size
                    } else {
                        val enter = fadeIn(animationSpec = tween(AnimationDuration))
                        val exit = fadeOut(animationSpec = tween(AnimationDuration))
                        val size = SizeTransform(clip = false) { _, _ ->
                            tween(
                                AnimationDuration
                            )
                        }
                        enter with exit using size
                    }
                },
                label = "Validation Error Animation",
            ) {
                if (it != null) {
                    Row(Modifier.padding(top = 8.dp)) {
                        CompositionLocalProvider(
                            LocalTextStyle provides LocalTypography.current.captionRegular,
                            LocalContentColor provides LocalColors.current.error.c900,
                        ) {
                            onValidationError.invoke(it.errorMessage.asString())
                        }
                    }
                } else {
                    Box {}
                }
            }
        }
    }
}