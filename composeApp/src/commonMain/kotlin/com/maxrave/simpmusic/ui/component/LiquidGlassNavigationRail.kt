package com.maxrave.simpmusic.ui.component

import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.navigation.NavController
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.colorControls
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.Shadow
import com.maxrave.simpmusic.expect.ui.PlatformBackdrop
import com.maxrave.simpmusic.ui.theme.LocalAppleGlass
import com.maxrave.simpmusic.ui.theme.LocalIsDarkTheme
import com.maxrave.simpmusic.ui.theme.typo
import org.jetbrains.compose.resources.stringResource
import kotlin.math.sign
import kotlin.reflect.KClass

// The glass tab bar turned on its side (LiquidGlassTabBar.android.kt): a capsule of tabs that a
// frosted blob slides along, then Search in a glass circle of its own, the same 56dp as the bar's.
private val RailWidth = 72.dp
private val RailTabHeight = 60.dp

// Breathing room between the capsule's rounded ends and the blob on the first and last tab.
private val RailInset = 6.dp
private val RailBlobWidth = 64.dp
private val RailBlobHeight = 56.dp
private val RailSearchSize = 56.dp
private val RailSearchGap = 12.dp
private val RailEdgePadding = 12.dp
private val RailContentGap = 8.dp
private val RailShape = RoundedCornerShape(percent = 50)

/**
 * How far the page must start from the content panel's start edge to clear the rail, on top of the
 * safe-drawing start inset that the rail and the page both take.
 */
val LiquidGlassNavigationRailFootprint: Dp = RailEdgePadding + RailWidth + RailContentGap

/**
 * The tablet rail with liquid glass on: a vertical glass capsule of tabs with a sliding frosted
 * selection, followed by a glass Search circle, in the material of the phone's glass tab bar.
 *
 * It floats over the page instead of sitting in a column of its own, and must be composed as a
 * SIBLING of the box that records [backdrop], never inside it: glass drawn inside its own source
 * feeds back into itself. The page is padded by [LiquidGlassNavigationRailFootprint] so nothing
 * lies under the rail for good.
 *
 * The selected tab is App.kt's, shared with the bars and the flat rail; see [selectNavTab].
 */
@Composable
fun LiquidGlassNavigationRail(
    navController: NavController,
    backdrop: PlatformBackdrop,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    showAnalyticsTab: Boolean = false,
    showMixForYouTab: Boolean = false,
    reloadDestinationIfNeeded: (KClass<*>) -> Unit = { _ -> },
) {
    // `ordinal` is the tab's identity, not its position; see AppBottomNavigationBar. Search is not in
    // the capsule: it has its own circle below it, as in the bar.
    val tabs =
        listOfNotNull(
            BottomNavScreen.Home,
            BottomNavScreen.MixForYou.takeIf { showMixForYouTab },
            BottomNavScreen.Analytics.takeIf { showAnalyticsTab },
            BottomNavScreen.Library,
        )
    val layer = rememberGraphicsLayer()
    // Only the capsule records the sample; the blob and the Search circle read it. Not sampled under
    // a full-screen Now Playing sheet (LocalCoveredByNowPlaying).
    val luminance = rememberGlassLuminance(layer, enabled = !LocalCoveredByNowPlaying.current)
    val railInteraction = rememberGlassInteraction()
    val searchInteraction = rememberGlassInteraction()
    val isDark = LocalIsDarkTheme.current
    val appleGlass = LocalAppleGlass.current

    val selectedPosition = tabs.indexOfFirst { it.ordinal == selectedIndex }
    // While Search is the tab the blob is hidden, and it reappears where it left rather than
    // sweeping in from the first tab. A plain holder, not state: only this composition reads it.
    val lastPosition = remember { intArrayOf(0) }
    if (selectedPosition >= 0) lastPosition[0] = selectedPosition
    val blobOffset by animateDpAsState(
        RailTabHeight * lastPosition[0],
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 400f, visibilityThreshold = Dp.VisibilityThreshold),
        label = "glassRailBlob",
    )
    val select: (BottomNavScreen) -> Unit = { screen ->
        navController.selectNavTab(screen, selectedIndex, onSelectedIndexChange, reloadDestinationIfNeeded)
    }

    Column(
        modifier =
            modifier
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Start + WindowInsetsSides.Vertical))
                .padding(start = RailEdgePadding),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier
                .width(RailWidth)
                .height(RailTabHeight * tabs.size + RailInset * 2)
                // On the box that holds the glass, the blob and the tabs alike, so a press anywhere on
                // the capsule lifts it; observe-only, so the tabs still get their taps.
                .pointerInput(railInteraction) { railInteraction.detectPress(this) },
        ) {
            Box(
                Modifier
                    .matchParentSize()
                    .drawInteractiveGlass(
                        isDark,
                        backdrop,
                        layer,
                        { luminance.value },
                        RailShape,
                        railInteraction,
                        appleStyle = appleGlass,
                    ),
            )
            if (selectedPosition >= 0) {
                // The frosted blob behind the selected tab, the bar's selection indicator.
                Box(
                    Modifier
                        .offset {
                            IntOffset(
                                ((RailWidth - RailBlobWidth) / 2).roundToPx(),
                                (RailInset + (RailTabHeight - RailBlobHeight) / 2 + blobOffset).roundToPx(),
                            )
                        }.size(RailBlobWidth, RailBlobHeight)
                        .drawBackdrop(
                            backdrop = backdrop,
                            shape = { RailShape },
                            effects = {
                                val l = (luminance.value * 2f - 1f).let { sign(it) * it * it }
                                vibrancy()
                                // Apple glass saturates once; Classic stacks a second 1.5x on vibrancy().
                                if (!appleGlass) {
                                    colorControls(
                                        brightness = 0.05f,
                                        contrast = 1f,
                                        saturation = 1.5f,
                                    )
                                }
                                // Heavier than the capsule's, so the selection reads as frosted.
                                blur(
                                    (if (l > 0f) lerp(8f.dp.toPx(), 16f.dp.toPx(), l) else lerp(8f.dp.toPx(), 2f.dp.toPx(), -l)) +
                                        20f.dp.toPx(),
                                )
                            },
                            highlight = { Highlight.Default.copy(alpha = 0.6f) },
                            shadow = { Shadow(radius = 4f.dp, alpha = 0.4f) },
                            onDrawSurface = {
                                // The bar's blob veil: darker over a bright page in the dark theme, a
                                // faint grey in the light one so the blob stays lighter than a slab.
                                val lumNorm = ((luminance.value - 0.3f) / 0.5f).coerceIn(0f, 1f)
                                val darken =
                                    if (isDark) lerp(0.22f, 0.55f, lumNorm) else lerp(0.06f, 0.14f, lumNorm)
                                drawRect(Color.Black.copy(alpha = darken))
                            },
                        ),
                )
            }
            Column(Modifier.matchParentSize().padding(vertical = RailInset)) {
                tabs.forEachIndexed { position, screen ->
                    GlassRailTab(
                        screen = screen,
                        selected = position == selectedPosition,
                        onClick = { select(screen) },
                    )
                }
            }
        }
        Spacer(Modifier.height(RailSearchGap))
        val searchSelected = selectedIndex == BottomNavScreen.Search.ordinal
        Box(
            modifier =
                Modifier
                    .size(RailSearchSize)
                    .drawInteractiveGlass(
                        isDark,
                        backdrop,
                        // Only the capsule records the shared sample; Search must not overwrite it.
                        null,
                        { luminance.value },
                        CircleShape,
                        searchInteraction,
                        appleStyle = appleGlass,
                    ).clip(CircleShape)
                    .clickable(role = Role.Tab) { select(BottomNavScreen.Search) },
            contentAlignment = Alignment.Center,
        ) {
            // The capsule has no blob for Search, so the circle lights its own icon instead.
            CompositionLocalProvider(
                LocalContentColor provides
                    if (searchSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            ) {
                Box(Modifier.accentTint(enabled = searchSelected)) {
                    BottomNavScreen.Search.icon()
                }
            }
        }
    }
}

@Composable
private fun GlassRailTab(
    screen: BottomNavScreen,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
    Column(
        Modifier
            .size(width = RailWidth, height = RailTabHeight)
            .clip(RailShape)
            .clickable(
                interactionSource = null,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            ).accentTint(enabled = selected),
        verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CompositionLocalProvider(LocalContentColor provides color) {
            screen.icon()
            Text(
                text = stringResource(screen.title),
                style = typo().bodySmall,
                color = color,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 4.dp),
            )
        }
    }
}
