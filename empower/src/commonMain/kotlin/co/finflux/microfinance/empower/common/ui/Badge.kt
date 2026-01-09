package co.finflux.microfinance.empower.common.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.microfinance.empower.components.BadgeDefaults

@Composable
fun Badge(
    modifier: Modifier = Modifier,
    type: BadgeType = BadgeType.Default,
    content: @Composable () -> Unit
) {
    val badgeColors = when (type) {
        BadgeType.Default -> BadgeDefaults.badgeColors()
        BadgeType.Success -> BadgeDefaults.successBadgeColors()
        BadgeType.Warning -> BadgeDefaults.warningBadgeColors()
        BadgeType.Error -> BadgeDefaults.errorBadgeColors()
        BadgeType.Theme -> BadgeDefaults.themeBadgeColors()
    }
    co.finflux.microfinance.empower.components.Badge(modifier = modifier, colors = badgeColors) {
        content()
    }
}

enum class BadgeType {
    Default,
    Success,
    Warning,
    Error,
    Theme;

    val priority: Int
        get() = when (this) {
            Success -> 0
            Warning -> 1
            else -> DEFAULT_PRIORITY
        }

    companion object {
        private const val DEFAULT_PRIORITY = 2
    }
}
