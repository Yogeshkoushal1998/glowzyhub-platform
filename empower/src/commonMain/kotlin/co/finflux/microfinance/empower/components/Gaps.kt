package co.finflux.microfinance.empower.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.microfinance.empower.theme.EmpowerTheme

//--------------------------------HEIGHTS----------------------------------------------------//

val gapH2
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p2))

val gapH4
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p4))

val gapH8
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p8))

val gapH12
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p12))

val gapH16
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p16))


val gapH20
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p20))

val gapH24
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p24))

val gapH32
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p32))

val gapH48
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p48))

val gapH56
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p56))

val gapH72
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p72))

val gapH112
    @Composable get() = Spacer(modifier = Modifier.height(EmpowerTheme.sizes.p112))


//------------------------------------WIDTHS-------------------------------------------------//

val gapW2
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p2))

val gapW4
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p4))

val gapW8
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p8))

val gapW12
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p12))

val gapW16
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p16))

val gapW24
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p24))

val gapW32
    @Composable get() = Spacer(modifier = Modifier.width(EmpowerTheme.sizes.p32))


//------------------------------------Weight-------------------------------------------------//

val ColumnScope.fillGap
    @Composable get() = Spacer(modifier = Modifier.weight(1f))

val RowScope.fillGap
    @Composable get() = Spacer(modifier = Modifier.weight(1f))