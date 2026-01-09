@file:OptIn(ExperimentalResourceApi::class)

package co.finflux.microfinance.empower.common.ui

import Icon
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.empower.empower.generated.resources.Res
import co.finflux.microfinance.empower.components.IconButton
import co.finflux.microfinance.empower.components.LargeTopAppBar
import co.finflux.microfinance.empower.components.MediumTopAppBar
import co.finflux.microfinance.empower.components.Text
import co.finflux.microfinance.empower.components.TopAppBar
import co.finflux.microfinance.empower.components.TopAppBarColors
import co.finflux.microfinance.empower.components.TopAppBarDefaults
import co.finflux.microfinance.empower.components.TopAppBarScrollBehavior
import co.finflux.microfinance.empower.components.gapH8
import co.finflux.microfinance.empower.theme.EmpowerTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@Composable
fun CollapsableTopBar(
    modifier: Modifier = Modifier,
    title: String,
    description: String? = null,
    onBackPress: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors(),
    navIcon: DrawableResource,
    scrollBehavior: TopAppBarScrollBehavior? = null
) {
    val navigationIcon = if (onBackPress != null) navigationIcon(onBackPress, navIcon) else emptyComposable

    if (description == null) {
        MediumTopAppBar(
            modifier = modifier,
            title = {
                Text(title)
            },
            navigationIcon = navigationIcon,
            actions = actions,
            windowInsets = windowInsets,
            colors = colors,
            scrollBehavior = scrollBehavior
        )
    } else {
        LargeTopAppBar(
            modifier = modifier,
            actions = actions,
            title = {
                Column {
                    Text(title)
                    gapH8
                    Text(
                        description,
                        style = EmpowerTheme.typography.bodyB2,
                        color = EmpowerTheme.colors.secondary.c900
                    )
                }
            },
            smallTitle = {
                Text(title)
            },
            navigationIcon = navigationIcon, scrollBehavior = scrollBehavior
        )
    }
}

@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    title: String,
    description: String? = null,
    onBackPress: (() -> Unit)? = {},
    actions: @Composable RowScope.() -> Unit = {},
    navIcon: DrawableResource,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors()
) {
    val navigationIcon = if (onBackPress != null) navigationIcon(onBackPress, navigationIcon = navIcon) else emptyComposable

    TopAppBar(
        modifier = modifier,
        title = {
            Column {
                Text(
                    text = title,
                    style = EmpowerTheme.typography.headingH5,
                    color = EmpowerTheme.colors.secondary.c900,
                )
                description?.let {
                    gapH8
                    Text(
                        text = it,
                        style = EmpowerTheme.typography.bodyB2,
                        color = EmpowerTheme.colors.secondary.c700,
                    )
                }
            }
        },
        navigationIcon = navigationIcon,
        actions = actions,
        colors = colors
    )
}


@OptIn(ExperimentalResourceApi::class)


fun navigationIcon(onBackPress: () -> Unit, navigationIcon: DrawableResource): @Composable () -> Unit = {
    IconButton(onClick = onBackPress) {
        Icon(painterResource(navigationIcon), contentDescription = "Back")
    }
}

private val emptyComposable: @Composable () -> Unit = { }