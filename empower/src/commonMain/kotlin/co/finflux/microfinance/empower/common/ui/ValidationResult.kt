package co.finflux.microfinance.empower.common.ui


import androidx.compose.runtime.Stable

sealed interface ValidationResult {
    object Success : ValidationResult

    data class Error(val validationErrors: Map<String, ValidationError>) : ValidationResult
}

fun ValidationResult.onSuccess(successBlock: () -> Unit): ValidationResult {
    if (this is ValidationResult.Success) {
        successBlock()
    }
    return this
}

fun ValidationResult.onError(errorBlock: (Map<String, ValidationError>) -> Unit): ValidationResult {
    if (this is ValidationResult.Error) {
        errorBlock(validationErrors)
    }
    return this
}

@Stable
data class ValidationError(val key: String, val errorMessage: ValidatorUiText)