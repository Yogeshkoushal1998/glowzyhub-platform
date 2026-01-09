package co.finflux.microfinance.empower.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.theme.EmpowerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
    sheetMaxWidth: Dp = BottomSheetDefaults.SheetMaxWidth,
    shape: Shape = BottomSheetDefaults.ExpandedShape,
    containerColor: Color = BottomSheetDefaults.ContainerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = BottomSheetDefaults.Elevation,
    scrimColor: Color = BottomSheetDefaults.ScrimColor,
    content: @Composable ColumnScope.() -> Unit,
) {
    androidx.compose.material3.ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        sheetMaxWidth = sheetMaxWidth,
        shape = shape,
        containerColor = containerColor,
        contentColor = contentColor,
        tonalElevation = tonalElevation,
        scrimColor = scrimColor,
        content = content
    )
}

@Stable
object BottomSheetDefaults {
    val HiddenShape: Shape
        @Composable get() =
            EmpowerTheme.shapes.default

    val ExpandedShape: Shape
        @Composable get() =
            EmpowerTheme.shapes.bottomSheet

    val ContainerColor: Color
        @Composable get() =
            EmpowerTheme.colors.shades.white

    val Elevation = 1.dp

    val ScrimColor: Color
        @Composable get() =
            EmpowerTheme.colors.secondary.c900.copy(alpha = .8f)

    val SheetPeekHeight = 56.dp

    val SheetMaxWidth = 640.dp
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun rememberModalBottomSheetState(
    skipPartiallyExpanded: Boolean = false,
    confirmValueChange: (SheetValue) -> Boolean = { true },
) = androidx.compose.material3.rememberModalBottomSheetState(
    skipPartiallyExpanded,
    confirmValueChange
)