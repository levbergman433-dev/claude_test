package com.maxrave.simpmusic.ui.screen.home

import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.first
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.layout
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.maxrave.simpmusic.ui.component.settingGroupColor
import com.maxrave.simpmusic.ui.component.settingGroupHeaderStyle
import com.maxrave.simpmusic.ui.icon.Check
import com.maxrave.simpmusic.ui.icon.Replay
import com.maxrave.simpmusic.ui.icon.SimpIcons
import com.maxrave.simpmusic.ui.icon.Tune
import com.maxrave.simpmusic.ui.theme.UiPreset
import com.maxrave.simpmusic.ui.theme.UiPresetUndo
import com.maxrave.simpmusic.ui.theme.typo
import org.jetbrains.compose.resources.stringResource
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.settings_look_custom
import simpmusic.composeapp.generated.resources.settings_look_customize
import simpmusic.composeapp.generated.resources.settings_look_undo
import simpmusic.composeapp.generated.resources.settings_looks_header

private val LookCardShape = RoundedCornerShape(24.dp)

// The preview sits 8dp inside the card, so its corners follow the card's at that inset.
private val LookPreviewShape = RoundedCornerShape(16.dp)

// Page colours the previews are painted with: Dark's tone-6 grey and a light page for System's
// light half. Fixed rather than taken from the theme, because a card shows ITS look, not the
// current one.
private val PreviewDarkPage = Color(0xFF131313)
private val PreviewLightPage = Color(0xFFF2F2F7)

// A bar on System's split page straddles both halves, so it gets a mid grey that reads on either.
private val PreviewSplitSurface = Color(0xFF3A3A3C)

/**
 * Settings > Looks: one card per [UiPreset], scrolling sideways. Tapping a card applies its look;
 * the card of the look that is on carries a check and an accent border. While no look matches the
 * stored settings the header says "Custom", and right after a look is applied an Undo chip puts
 * every setting it changed back.
 *
 * [active] is null both while the settings are still loading and when the user has made the look
 * their own; [loaded] tells the two apart, so "Custom" never flashes up before the real values land.
 * [onCustomize] adds a chip that opens the Appearance page; the landing page passes it, the
 * Appearance page itself does not.
 */
@Composable
internal fun SettingsLooksCarousel(
    active: UiPreset?,
    loaded: Boolean,
    undo: UiPresetUndo?,
    onApply: (UiPreset) -> Unit,
    onUndo: () -> Unit,
    modifier: Modifier = Modifier,
    onCustomize: (() -> Unit)? = null,
) {
    // Undo only while the look it would undo is still the one on: once the user changes a setting
    // by hand, restoring the snapshot would quietly throw that change away too.
    val showUndo = undo != null && active != null && undo.preset == active
    val rowState = rememberLazyListState()
    // On the first read, bring the card that is on into view if it starts off screen. Only then:
    // tapping a card must not slide the row under the finger.
    LaunchedEffect(loaded) {
        if (!loaded || active == null) return@LaunchedEffect
        // When the values are already in memory (a second visit), this runs before the row's first
        // layout, which reports no visible cards at all; reading that would scroll every time, even
        // to a card already in view. Wait for the cards to be laid out first.
        snapshotFlow { rowState.layoutInfo.totalItemsCount }.first { it > 0 }
        val info = rowState.layoutInfo
        val shown =
            info.visibleItemsInfo.any {
                it.index == active.ordinal && it.offset >= info.viewportStartOffset && it.offset + it.size <= info.viewportEndOffset
            }
        if (!shown) rowState.scrollToItem(active.ordinal)
    }
    Column(modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().height(32.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // The same small header the setting groups wear, so the carousel reads as one of them.
            Text(
                text = stringResource(Res.string.settings_looks_header).toUpperCase(Locale.current),
                style = settingGroupHeaderStyle(),
                maxLines = 1,
                modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
            )
            AnimatedVisibility(visible = showUndo) {
                LooksChip(
                    text = stringResource(Res.string.settings_look_undo),
                    icon = SimpIcons.Replay,
                    emphasized = true,
                    onClick = onUndo,
                )
            }
            if (loaded && active == null) {
                LooksChip(
                    text = stringResource(Res.string.settings_look_custom),
                    icon = SimpIcons.Tune,
                    emphasized = false,
                    onClick = onCustomize,
                )
            } else if (onCustomize != null) {
                LooksChip(
                    text = stringResource(Res.string.settings_look_customize),
                    icon = SimpIcons.Tune,
                    emphasized = false,
                    onClick = onCustomize,
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        LazyRow(
            state = rowState,
            // Runs out to the screen edges while the first card still lines up with the groups
            // below: the Settings list is padded 16dp a side, so the row reaches back over that
            // padding and returns it as content padding.
            modifier = Modifier.fillMaxWidth().bleedHorizontally(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(UiPreset.entries, key = { it.name }) { preset ->
                LookCard(
                    preset = preset,
                    selected = preset == active,
                    onClick = { if (preset != active) onApply(preset) },
                )
            }
        }
    }
}

@Composable
private fun LookCard(
    preset: UiPreset,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val borderColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.outlineVariant.copy(alpha = 0.5f),
        label = "lookBorderColor",
    )
    val borderWidth by animateDpAsState(
        targetValue = if (selected) 2.dp else 0.5.dp,
        label = "lookBorderWidth",
    )
    Column(
        modifier =
            Modifier
                .width(132.dp)
                .height(176.dp)
                .clip(LookCardShape)
                .background(settingGroupColor().copy(alpha = 0.5f))
                .border(borderWidth, borderColor, LookCardShape)
                .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
                .padding(8.dp),
    ) {
        Box(Modifier.fillMaxWidth().height(96.dp)) {
            LookPreview(
                preset = preset,
                modifier = Modifier.fillMaxWidth().height(96.dp).clip(LookPreviewShape),
            )
            if (selected) {
                Box(
                    modifier =
                        Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(colors.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = SimpIcons.Check,
                        contentDescription = null,
                        tint = colors.onPrimary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(preset.title),
            style = typo().titleSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = stringResource(preset.blurb),
            style = typo().bodySmall,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
    }
}

/**
 * A thumbnail of the look: its page, a large title, two artwork tiles, the accent, and the mini
 * player over the tab bar, both drawn as glass or as a flat surface the way the look draws them.
 */
@Composable
private fun LookPreview(
    preset: UiPreset,
    modifier: Modifier = Modifier,
) {
    // Material You's accent is the wallpaper's, which only the live theme knows.
    val accent = preset.previewAccent ?: MaterialTheme.colorScheme.primary
    val page = preset.previewPage
    val glass = preset.previewGlass
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        if (page != null) {
            drawRect(page)
        } else {
            // System: light on one half, dark on the other.
            drawRect(PreviewLightPage, size = Size(w / 2f, h))
            drawRect(PreviewDarkPage, topLeft = Offset(w / 2f, 0f), size = Size(w - w / 2f, h))
        }
        // The title and tiles sit on the left, which is System's light half.
        val ink = if (page == null) Color.Black else Color.White
        val left = 10.dp.toPx()

        // Large title and a subtitle line.
        drawRoundRect(
            color = ink.copy(alpha = 0.85f),
            topLeft = Offset(left, 10.dp.toPx()),
            size = Size(w * 0.38f, 6.dp.toPx()),
            cornerRadius = CornerRadius(3.dp.toPx()),
        )
        drawRoundRect(
            color = ink.copy(alpha = 0.35f),
            topLeft = Offset(left, 20.dp.toPx()),
            size = Size(w * 0.24f, 4.dp.toPx()),
            cornerRadius = CornerRadius(2.dp.toPx()),
        )
        // The accent, top right.
        drawCircle(color = accent, radius = 5.dp.toPx(), center = Offset(w - 14.dp.toPx(), 14.dp.toPx()))

        // Two artwork tiles: one in the accent, one neutral.
        val tile = 18.dp.toPx()
        val tileTop = 30.dp.toPx()
        drawRoundRect(
            color = accent.copy(alpha = 0.9f),
            topLeft = Offset(left, tileTop),
            size = Size(tile, tile),
            cornerRadius = CornerRadius(4.dp.toPx()),
        )
        drawRoundRect(
            color = ink.copy(alpha = 0.16f),
            topLeft = Offset(left + tile + 4.dp.toPx(), tileTop),
            size = Size(tile, tile),
            cornerRadius = CornerRadius(4.dp.toPx()),
        )

        val surface = if (page == null) PreviewSplitSurface else lerp(page, Color.White, 0.14f)

        // Mini player: cover in the accent, two lines of text, a play button.
        val miniTop = h - 43.dp.toPx()
        val miniHeight = 18.dp.toPx()
        val miniLeft = 8.dp.toPx()
        val miniWidth = w - 16.dp.toPx()
        drawBar(Offset(miniLeft, miniTop), Size(miniWidth, miniHeight), glass, surface)
        val miniCenterY = miniTop + miniHeight / 2f
        val cover = 12.dp.toPx()
        drawRoundRect(
            color = accent,
            topLeft = Offset(miniLeft + 3.dp.toPx(), miniCenterY - cover / 2f),
            size = Size(cover, cover),
            cornerRadius = CornerRadius(3.dp.toPx()),
        )
        val textLeft = miniLeft + 3.dp.toPx() + cover + 5.dp.toPx()
        drawRoundRect(
            color = Color.White.copy(alpha = 0.85f),
            topLeft = Offset(textLeft, miniCenterY - 4.dp.toPx()),
            size = Size(miniWidth * 0.32f, 3.dp.toPx()),
            cornerRadius = CornerRadius(1.5.dp.toPx()),
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.4f),
            topLeft = Offset(textLeft, miniCenterY + 1.5.dp.toPx()),
            size = Size(miniWidth * 0.2f, 3.dp.toPx()),
            cornerRadius = CornerRadius(1.5.dp.toPx()),
        )
        val playX = miniLeft + miniWidth - 11.dp.toPx()
        val playHalf = 3.5.dp.toPx()
        val play =
            Path().apply {
                moveTo(playX - playHalf * 0.8f, miniCenterY - playHalf)
                lineTo(playX + playHalf, miniCenterY)
                lineTo(playX - playHalf * 0.8f, miniCenterY + playHalf)
                close()
            }
        drawPath(play, Color.White.copy(alpha = 0.9f))

        // Tab bar: three tabs, the first one selected in the accent.
        val barTop = h - 19.dp.toPx()
        val barHeight = 12.dp.toPx()
        val barLeft = w * 0.2f
        val barWidth = w * 0.6f
        drawBar(Offset(barLeft, barTop), Size(barWidth, barHeight), glass, surface)
        listOf(0.25f, 0.5f, 0.75f).forEachIndexed { index, at ->
            drawCircle(
                color = if (index == 0) accent else Color.White.copy(alpha = 0.55f),
                radius = 2.2.dp.toPx(),
                center = Offset(barLeft + barWidth * at, barTop + barHeight / 2f),
            )
        }
    }
}

/** A pill-shaped bar: frosted glass with a bright rim, or a flat [surface]. */
private fun DrawScope.drawBar(
    topLeft: Offset,
    size: Size,
    glass: Boolean,
    surface: Color,
) {
    val radius = CornerRadius(size.height / 2f)
    if (glass) {
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.24f), Color.White.copy(alpha = 0.08f)), startY = topLeft.y, endY = topLeft.y + size.height),
            topLeft = topLeft,
            size = size,
            cornerRadius = radius,
        )
        drawRoundRect(
            color = Color.White.copy(alpha = 0.35f),
            topLeft = topLeft,
            size = size,
            cornerRadius = radius,
            style = Stroke(width = 1.dp.toPx()),
        )
    } else {
        drawRoundRect(color = surface, topLeft = topLeft, size = size, cornerRadius = radius)
    }
}

@Composable
private fun LooksChip(
    text: String,
    icon: ImageVector,
    emphasized: Boolean,
    onClick: (() -> Unit)?,
) {
    val colors = MaterialTheme.colorScheme
    val content = if (emphasized) colors.primary else colors.onSurface
    Row(
        modifier =
            Modifier
                .padding(end = 8.dp)
                .clip(CircleShape)
                .background(if (emphasized) colors.primary.copy(alpha = 0.16f) else colors.surfaceContainerHigh)
                .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
                .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = content,
            modifier = Modifier.size(14.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = text,
            style = typo().bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = content,
            maxLines = 1,
        )
    }
}

/**
 * Measures the content [bleed] wider on each side than it is given and centres it, so a row inside
 * a padded column can run out to the edges of the screen. The column clips its content only
 * vertically, which is what lets the extra width show.
 */
private fun Modifier.bleedHorizontally(bleed: Dp): Modifier =
    layout { measurable, constraints ->
        if (!constraints.hasBoundedWidth) {
            val placeable = measurable.measure(constraints)
            return@layout layout(placeable.width, placeable.height) { placeable.place(0, 0) }
        }
        val extra = (bleed * 2).roundToPx()
        val wide = constraints.maxWidth + extra
        val placeable = measurable.measure(constraints.copy(minWidth = wide, maxWidth = wide))
        layout(constraints.maxWidth, placeable.height) { placeable.place(-extra / 2, 0) }
    }
