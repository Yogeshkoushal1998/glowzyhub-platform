import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import co.finflux.microfinance.empower.components.Card
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun Dialog(
    modifier: Modifier=Modifier,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
           usePlatformDefaultWidth = false
        )
    ) {
        Card(modifier = modifier.fillMaxWidth().padding(PaddingValues(EmpowerTheme.sizes.p20)), content = content)
    }
}