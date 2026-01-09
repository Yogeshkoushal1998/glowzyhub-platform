package co.finflux.microfinance.empower.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.common.ui.UiTextEvents
import co.finflux.microfinance.empower.theme.EmpowerTheme

@Composable
fun Scaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    containerColor: Color = EmpowerTheme.colors.neutral.c50,
    contentColor: Color = EmpowerTheme.colors.secondary.c900,
    contentPadding: PaddingValues = ScaffoldDefaults.defaultScreenPaddingValues,
    contentWindowInsets: WindowInsets = androidx.compose.material3.ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var snackBarType by rememberSaveable { mutableStateOf(SnackBarType.ERROR) }
    androidx.compose.material3.Scaffold(
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        containerColor = containerColor,
        contentColor = contentColor,
        contentWindowInsets = contentWindowInsets,
        content = { paddingValues ->
            val bottomPadding =
                paddingValues.calculateBottomPadding() + contentPadding.calculateBottomPadding()
            val topPadding =
                paddingValues.calculateTopPadding() + contentPadding.calculateTopPadding()
            val startPadding =
                paddingValues.calculateStartPadding(LocalLayoutDirection.current) +
                        contentPadding.calculateStartPadding(
                            LocalLayoutDirection.current
                        )
            val endPadding =
                paddingValues.calculateEndPadding(LocalLayoutDirection.current) + contentPadding.calculateEndPadding(
                    LocalLayoutDirection.current
                )
            val event = UiTextEvents.event
            LaunchedEffect(event) {
                event.collect { uiTextEvent ->
                    snackBarType = SnackBarType.of(uiTextEvent.type)
                    snackbarHostState.showSnackbar(uiTextEvent.uiText.asStringRes())
                }
            }
            content(
                PaddingValues(
                    top = topPadding,
                    bottom = bottomPadding,
                    start = startPadding,
                    end = endPadding
                )
            )
            Box(modifier = Modifier.fillMaxSize()) {
                LBSnackBarHost(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    snackbarHostState = snackbarHostState,
                    snackBarType = snackBarType
                )
            }
        }
    )
}

object ScaffoldDefaults {
    val defaultScreenPaddingValues = PaddingValues(20.dp)
}