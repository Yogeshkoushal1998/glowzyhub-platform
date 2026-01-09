import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun LinearProgressBar(
    progress: Float,
) {
    LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier.height(EmpowerTheme.sizes.p12).clip(EmpowerTheme.shapes.medium),
        color = EmpowerTheme.colors.secondary.c500,
        trackColor = EmpowerTheme.colors.secondary.c50,
        strokeCap = StrokeCap.Round,
    )
}

@Composable
fun HorizontalLoader() {
    LinearProgressIndicator(
        modifier = Modifier
            .fillMaxWidth()
            .height(EmpowerTheme.sizes.p4),
        color = EmpowerTheme.colors.primary.c900,
    )
}