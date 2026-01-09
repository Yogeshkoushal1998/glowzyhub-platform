package co.finflux.microfinance.empower.components

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun CircularProgressIndicator(
    modifier: Modifier = Modifier,
) {
    CircularProgressIndicator(
        modifier = modifier,
        color = EmpowerTheme.colors.primary.c900,
    )
}