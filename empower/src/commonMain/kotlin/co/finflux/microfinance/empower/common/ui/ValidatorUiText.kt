package co.finflux.microfinance.empower.common.ui

import androidx.compose.runtime.Composable
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

@Suppress("SpreadOperator")
sealed class ValidatorUiText {
    data class DynamicString(val value: String) : ValidatorUiText()

    class StringRes @OptIn(ExperimentalResourceApi::class) constructor(
        val resId: org.jetbrains.compose.resources.StringResource,
        vararg val args: Any = emptyArray()
    ) : ValidatorUiText()

    @OptIn(ExperimentalResourceApi::class)
    @Composable
    fun asString(): String {
        return when (this) {
            is DynamicString -> value
            is StringRes -> stringResource(resId, *args)
        }
    }

    @OptIn(ExperimentalResourceApi::class)
    suspend fun asStringRes(): String {
        return when (this) {
            is DynamicString -> value
            is StringRes -> getString(resId, *args)
        }
    }
}

object UiTextEvents {

    private val _Validator_uiTextEvents = MutableSharedFlow<UiTextEventData>(
        replay = 0,
        extraBufferCapacity = 64,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val event: SharedFlow<UiTextEventData> = _Validator_uiTextEvents

    suspend fun sendText(validatorUiText: ValidatorUiText, validatorUiTextType: String = UiTextType.ERROR.code) {
        _Validator_uiTextEvents.emit(
            UiTextEventData(
                uiText = validatorUiText,
                type = validatorUiTextType
            )
        )
    }
}

data class UiTextEventData(val uiText: ValidatorUiText, val type: String)