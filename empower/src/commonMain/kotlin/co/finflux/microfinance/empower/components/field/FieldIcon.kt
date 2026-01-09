package co.finflux.microfinance.empower.components.field

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.components.IconButton

@Composable
internal fun FieldIcon(
    layoutId: String,
    onClick: (() -> Unit)?,
    icon: @Composable () -> Unit,
    modifier: Modifier,
) {
    Box(
        modifier
            .layoutId(layoutId)
            .sizeIn(maxWidth = 16.dp, maxHeight = 16.dp)
    ) {
        if (onClick != null) {
            IconButton(
                onClick = onClick,
                content = icon
            )
        } else {
            icon()
        }
    }
}
