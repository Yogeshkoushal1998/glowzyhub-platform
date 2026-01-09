package co.finflux.microfinance.empower.components

import Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.size
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple.RippleTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import co.finflux.microfinance.empower.theme.EmpowerTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun BottomNavigation(
    topLevelDestinations: List<TopLevelDestination>,
    selected: TopLevelDestination,
    onClick: (TopLevelDestination) -> Unit,
) {
    CompositionLocalProvider(LocalRippleTheme provides NoRippleTheme) {
        androidx.compose.material3.NavigationBar(
            containerColor = EmpowerTheme.colors.shades.white,
            tonalElevation = EmpowerTheme.sizes.p4,
        ) {
            topLevelDestinations.forEach { destination ->
                NavigationBarItem(
                    selected = selected == destination,
                    label = {
                        Text(text = stringResource(destination.text))
                    },
                    icon = {
                        when (destination.icon) {
                            is BottomNavIcon.DrawableRes -> Icon(
                                modifier = Modifier.size(EmpowerTheme.sizes.p24),
                                painter = painterResource(destination.icon.icon),
                                contentDescription = stringResource(destination.text),
                            )

                            is BottomNavIcon.NetworkImage -> NetworkImage(
                                modifier = Modifier.size(EmpowerTheme.sizes.p24)
                                    .clip(EmpowerTheme.shapes.circle),
                                imageUrl = destination.icon.url,
                                contentDescription = stringResource(destination.text)
                            )
                            is BottomNavIcon.ImageBitMap -> if(destination.icon.image!=null) {
                                Image(
                                    modifier = Modifier.size(EmpowerTheme.sizes.p24)
                                        .clip(EmpowerTheme.shapes.circle),
                                    bitmap = destination.icon.image,
                                    contentScale = ContentScale.Crop,
                                    contentDescription = "profile image"
                                )
                            }
                            else{
                                Icon(
                                    painter = painterResource(destination.icon.defaultImage),
                                    contentDescription = "Default Profile Image",
                                    modifier = Modifier.size(EmpowerTheme.sizes.p24)
                                )
                            }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors().copy(
                        selectedIconColor = EmpowerTheme.colors.shades.black,
                        selectedTextColor = EmpowerTheme.colors.shades.black,
                        unselectedIconColor = EmpowerTheme.colors.neutral.c900,
                        unselectedTextColor = EmpowerTheme.colors.neutral.c900,
                        selectedIndicatorColor = EmpowerTheme.colors.shades.white.copy(alpha = 0f),
                    ),
                    onClick = {
                        onClick(destination)
                    },
                    interactionSource = remember { MutableInteractionSource() }
                )
            }
        }
    }
}

data class TopLevelDestination(
    val icon: BottomNavIcon,
    val text: StringResource
)

sealed interface BottomNavIcon {
    data class DrawableRes(val icon: DrawableResource) : BottomNavIcon
    data class NetworkImage(val url: String) : BottomNavIcon
    data class ImageBitMap(val image: ImageBitmap?, val defaultImage: DrawableResource) : BottomNavIcon
}

private object NoRippleTheme : RippleTheme {
    @Composable
    override fun defaultColor() = EmpowerTheme.colors.shades.white.copy(alpha = 0.0f)

    @Composable
    override fun rippleAlpha(): RippleAlpha = RippleAlpha(0.0f,0.0f,0.0f,0.0f)
}

