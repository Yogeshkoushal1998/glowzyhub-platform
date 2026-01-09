package co.finflux.microfinance.empower.components

import Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import co.finflux.empower.empower.generated.resources.Res
import co.finflux.empower.empower.generated.resources.ic_circle_check_24
import co.finflux.empower.empower.generated.resources.ic_failed_24
import co.finflux.empower.empower.generated.resources.ic_warning_24
import co.finflux.microfinance.empower.theme.EmpowerTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun LBSnackBarHost(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    snackBarType: SnackBarType = SnackBarType.ERROR
) {
    SnackbarHost(
        hostState = snackbarHostState,
        modifier = modifier,
        snackbar = { data ->
            LBSnackBar(
                snackbarData = data,
                modifier = modifier,
                snackBarType = snackBarType
            )
        }
    )
}

@Composable
fun LBSnackBar(
    modifier: Modifier = Modifier,
    snackbarData: SnackbarData,
    snackBarType: SnackBarType = SnackBarType.ERROR
) {
    Row(
        modifier = modifier.fillMaxWidth()
            .padding(EmpowerTheme.sizes.p16),
    ){
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(snackBarType.bgColor(), shape = EmpowerTheme.shapes.medium)
                .border(EmpowerTheme.sizes.p1, snackBarType.borderColor(), shape = EmpowerTheme.shapes.medium)
                .padding(EmpowerTheme.sizes.p12)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    modifier = Modifier.size(EmpowerTheme.sizes.p24),
                    painter = painterResource(snackBarType.icon),
                    contentDescription = null,
                    tint = Color.Unspecified,
                )
                gapW8
                Text(
                    text = snackbarData.visuals.message,
                    style = EmpowerTheme.typography.captionSemiBold,
                    color = EmpowerTheme.colors.secondary.c900,
                )
            }
        }
    }
}

enum class SnackBarType(val code: String,val icon: DrawableResource) {
    SUCCESS("success",Res.drawable.ic_circle_check_24),
    WARNING("warning",Res.drawable.ic_warning_24),
    ERROR("error",Res.drawable.ic_failed_24);

    @Composable
    fun bgColor(): Color {
        return when (this) {
            SUCCESS -> EmpowerTheme.colors.success.c50
            WARNING -> EmpowerTheme.colors.warning.c50
            ERROR -> EmpowerTheme.colors.error.c50
        }
    }

    @Composable
    fun borderColor(): Color {
        return when (this) {
            SUCCESS -> EmpowerTheme.colors.success.c100
            WARNING -> EmpowerTheme.colors.warning.c100
            ERROR -> EmpowerTheme.colors.error.c100
        }
    }

    companion object {
        fun of(code: String): SnackBarType {
            return when (code) {
                SUCCESS.code -> SUCCESS
                WARNING.code -> WARNING
                ERROR.code -> ERROR
                else -> ERROR
            }
        }
    }
}