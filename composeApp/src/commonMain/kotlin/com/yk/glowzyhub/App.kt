package com.yk.glowzyhub

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import co.finflux.microfinance.empower.components.IconButton
import co.finflux.microfinance.empower.components.IconButtonColors
import co.finflux.microfinance.empower.components.IconButtonDefaults
import co.finflux.microfinance.empower.components.Scaffold
import co.finflux.microfinance.empower.components.TopAppBarDefaults
import co.finflux.microfinance.empower.theme.EmpowerTheme
import co.finflux.microfinance.empower_test.theme.InterTypography
import glowzyhub.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.painterResource


@Composable
internal fun App() = EmpowerTheme(typography = InterTypography()) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeTopAppBar(scrollBehavior)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = innerPadding,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            item {
                Icons()
            }
        }
    }

}

@Composable
fun Icons() {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = EmpowerTheme.sizes.p16),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TitleIconButton(
            title = "Share Receipt",
            onClick = {

            },
            content = {
                Icon(
                    painter = painterResource(Res.drawable.zap),
                    contentDescription = null
                )
            }
        )
        TitleIconButton(
            title = "Download Receipt",
            onClick = {

            },
            content = {
                Icon(
                    painter = painterResource(Res.drawable.zap),
                    contentDescription = null
                )
            }
        )
        TitleIconButton(
            title = "Contact Support",
            onClick = {

            },
            content = {
                Icon(
                    painter = painterResource(Res.drawable.zap),
                    contentDescription = null
                )
            }
        )
    }
}

@Composable
fun TitleIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.primaryIconButtonColors(),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier.clickable(
            enabled = enabled,
            onClick = onClick,
            interactionSource = interactionSource,
            indication = null
        ),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            content = content
        )
        co.finflux.microfinance.empower.components.Text(
            text = title.replace(" ", "\n"),
            style = EmpowerTheme.typography.captionSemiBold,
            textAlign = TextAlign.Center,
            color = EmpowerTheme.colors.secondary.c900
        )
    }
}
