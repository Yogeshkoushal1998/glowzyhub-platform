package ui

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import co.finflux.microfinance.empower.components.PullToRefreshContainer
import co.finflux.microfinance.empower.components.PullToRefreshState
import co.finflux.microfinance.empower.components.ScaffoldDefaults

@Composable
fun BoxScope.ScaffoldPullToRefresh(
    modifier: Modifier = Modifier,
    state: PullToRefreshState,
    innerPadding: PaddingValues,
    isRefresh: Boolean,
    onRefresh: () -> Unit
) {
    PullToRefreshContainer(
        state = state,
        modifier = modifier.offset {
            IntOffset(
                0,
                innerPadding.calculateTopPadding()
                    .roundToPx()
                        -
                        ScaffoldDefaults.defaultScreenPaddingValues.calculateTopPadding()
                            .roundToPx()
            )
        }
            .align(Alignment.TopCenter),
    )

    if (state.isRefreshing) {
        LaunchedEffect(true) {
            onRefresh()
        }
    }

    LaunchedEffect(isRefresh) {
        if (isRefresh) {
            state.startRefresh()
        } else {
            state.endRefresh()
        }
    }
}