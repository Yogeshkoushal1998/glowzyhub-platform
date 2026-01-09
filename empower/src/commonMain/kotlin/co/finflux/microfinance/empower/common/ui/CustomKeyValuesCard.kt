package co.finflux.microfinance.empower.common.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.finflux.microfinance.empower.components.Card
import co.finflux.microfinance.empower.components.CardDefaults
import co.finflux.microfinance.empower.components.HorizontalDivider
import co.finflux.microfinance.empower.components.Text
import co.finflux.microfinance.empower.components.gapH8
import co.finflux.microfinance.empower.components.gapW32
import co.finflux.microfinance.empower.theme.EmpowerTheme

const val maxValueLength = 25

@Composable
fun CustomKeyValuesCard(
    data: List<KeyValueEntry>,
    title: String? = null,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = CardDefaults.padding
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        contentPadding = contentPadding,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            title?.let {
                Text(
                    text = title,
                    style = EmpowerTheme.typography.subHeadingS2,
                    color = EmpowerTheme.colors.secondary.c900,
                )
                gapH8
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = EmpowerTheme.sizes.p2,
                    color = EmpowerTheme.colors.neutral.c50
                )
                gapH8
            }
            data.forEach { entry ->
                if (entry.value.length > maxValueLength) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = EmpowerTheme.sizes.p4),
                    ) {
                        Text(
                            text = entry.key,
                            style = EmpowerTheme.typography.subHeadingS2,
                            color = EmpowerTheme.colors.secondary.c900,

                            )
                    }
                    Text(
                        text = entry.value,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = EmpowerTheme.sizes.p8),
                        softWrap = true,
                        style = EmpowerTheme.typography.bodyB2,
                        color = EmpowerTheme.colors.secondary.c900,
                    )
                    if (entry.showDivider) {
                        HorizontalDivider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = EmpowerTheme.sizes.p2,
                            color = EmpowerTheme.colors.neutral.c50
                        )
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = EmpowerTheme.sizes.p8),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = entry.key,
                            style = EmpowerTheme.typography.subHeadingS2,
                            color = EmpowerTheme.colors.secondary.c900,
                        )
                        Text(
                            text = entry.value,
                            softWrap = true,
                            style = EmpowerTheme.typography.bodyB2,
                            color = EmpowerTheme.colors.secondary.c900,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CustomKeyValueCard(
    modifier: Modifier = Modifier,
    data: Map<String, @Composable () -> Unit>,
    title: String? = null,
    contentPadding: PaddingValues? = null
) {
    Card(
        modifier = modifier,
        contentPadding = contentPadding ?: PaddingValues(EmpowerTheme.sizes.p16)
    ) {
        title?.let {
            Text(
                text = title,
                style = EmpowerTheme.typography.subHeadingS2,
                color = EmpowerTheme.colors.secondary.c900,
            )
            gapH8
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = EmpowerTheme.sizes.p2,
                color = EmpowerTheme.colors.neutral.c50
            )
            gapH8
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            data.forEach { (key, valueComposable) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = EmpowerTheme.sizes.p8),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = key,
                        style = EmpowerTheme.typography.subHeadingS2,
                        color = EmpowerTheme.colors.secondary.c900,
                    )
                    gapW32
                   valueComposable()
                }
            }
        }
    }
}
data class KeyValueEntry(
    val key: String,
    val value: String,
    val showDivider: Boolean = false
)