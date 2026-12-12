package com.maxrave.simpmusic.ui.component

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.maxrave.simpmusic.expect.ui.PlatformBackdrop
import com.maxrave.simpmusic.viewModel.SharedViewModel
import kotlin.reflect.KClass

@Composable
actual fun LiquidGlassAppBottomNavigationBar(
    navController: NavController,
    backdrop: PlatformBackdrop,
    viewModel: SharedViewModel,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    isScrolledToTop: Boolean,
    showAnalyticsTab: Boolean,
    showMixForYouTab: Boolean,
    onOpenNowPlaying: () -> Unit,
    liquidGlass: Boolean,
    inlineMiniPlayer: Boolean,
    reloadDestinationIfNeeded: (KClass<*>) -> Unit,
) {
}